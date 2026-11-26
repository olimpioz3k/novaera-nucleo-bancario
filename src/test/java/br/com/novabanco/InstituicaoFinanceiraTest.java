package br.com.novabanco;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class InstituicaoFinanceiraTest {

    @Test
    void deveRegistrarMovimentacoesEConsultarPorStreams() {
        InstituicaoFinanceira banco = new InstituicaoFinanceira("NovaEra Bank");
        Titular t1 = new Titular("Mariana Costa", "41287654321");
        Titular t2 = new Titular("Pedro Henrique", "98712345600");

        banco.cadastrarConta(new ContaCorrentePadrao("NE-1", t1, 1000.00, 200.00));
        banco.cadastrarConta(new ContaRendimento("NE-2", t2, 3000.00, 0.01));

        banco.registrarDeposito("NE-1", 500.00);
        banco.registrarSaque("NE-2", 400.00);
        banco.executarFechamentoGeral();

        assertTrue(banco.localizarConta("NE-1").isPresent());
        assertTrue(banco.localizarConta("NE-999").isEmpty());

        List<ContaBancaria> acimaDe2000 = banco.filtrarPorSaldoMinimo(2000.00);
        assertEquals(1, acimaDe2000.size());
        assertEquals("NE-2", acimaDe2000.get(0).getCodigoConta());

        assertEquals(2, banco.extratoDaConta("NE-1").size());
        assertEquals(2, banco.extratoDaConta("NE-2").size());
    }

    @Test
    void deveImpedirCadastroDeContaDuplicada() {
        InstituicaoFinanceira banco = new InstituicaoFinanceira("NovaEra Bank");
        Titular t1 = new Titular("Mariana Costa", "41287654321");
        banco.cadastrarConta(new ContaRendimento("NE-1", t1, 500.00));

        assertThrows(OperacaoInvalidaException.class,
                () -> banco.cadastrarConta(new ContaRendimento("NE-1", t1, 900.00)));
    }
}
