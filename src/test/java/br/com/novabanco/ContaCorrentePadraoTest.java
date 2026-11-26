package br.com.novabanco;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContaCorrentePadraoTest {

    private Titular titular;
    private ContaCorrentePadrao conta;

    @BeforeEach
    void prepararCenario() {
        titular = new Titular("Mariana Costa", "41287654321");
        conta = new ContaCorrentePadrao("NE-1001", titular, 1000.00, 400.00);
    }

    @Test
    void devePermitirDepositoESaqueComLimiteDeCredito() {
        conta.creditar(250.00);
        conta.debitar(1500.00);
        assertEquals(-250.00, conta.getSaldoAtual(), 0.001);
        assertEquals(150.00, conta.calcularLimiteDisponivel(), 0.001);
    }

    @Test
    void deveBloquearSaqueAcimaDoSaldoMaisLimite() {
        FundosInsuficientesException erro = assertThrows(
                FundosInsuficientesException.class,
                () -> conta.debitar(1450.00)
        );
        assertEquals(1400.00, erro.getDisponivel(), 0.001);
        assertEquals(1450.00, erro.getSolicitado(), 0.001);
    }

    @Test
    void deveCobrarTarifaNoCicloMensalECalcularTributo() {
        assertEquals(15.00, conta.calcularTributo(), 0.001);
        conta.processarCicloMensal();
        assertEquals(985.10, conta.getSaldoAtual(), 0.001);
    }

    @Test
    void deveRejeitarValoresInvalidosParaDepositoESaque() {
        assertThrows(OperacaoInvalidaException.class, () -> conta.creditar(0.0));
        assertThrows(OperacaoInvalidaException.class, () -> conta.debitar(-50.0));
    }
}
