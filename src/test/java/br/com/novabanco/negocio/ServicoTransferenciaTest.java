package br.com.novabanco.negocio;

import br.com.novabanco.ContaCorrentePadrao;
import br.com.novabanco.ContaRendimento;
import br.com.novabanco.FundosInsuficientesException;
import br.com.novabanco.OperacaoInvalidaException;
import br.com.novabanco.Titular;
import br.com.novabanco.armazenamento.RepositorioContas;
import br.com.novabanco.armazenamento.RepositorioContasMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServicoTransferenciaTest {

    private RepositorioContas repositorio;
    private ContaCorrentePadrao origem;
    private ContaRendimento destino;

    @BeforeEach
    void setup() {
        repositorio = new RepositorioContasMemoria();
        origem = new ContaCorrentePadrao("NE-10", new Titular("Mariana Costa", "41287654321"), 2000.00, 500.00);
        destino = new ContaRendimento("NE-20", new Titular("Pedro Henrique", "98712345600"), 1000.00);
        repositorio.salvar(origem);
        repositorio.salvar(destino);
    }

    @Test
    void deveTransferirComTarifaFixa() {
        ServicoTransferencia servico = new ServicoTransferencia(repositorio, new TarifaFixa(7.50));
        double tarifa = servico.transferir("NE-10", "NE-20", 600.00);

        assertEquals(7.50, tarifa, 0.001);
        assertEquals(1392.50, origem.getSaldoAtual(), 0.001);
        assertEquals(1600.00, destino.getSaldoAtual(), 0.001);
    }

    @Test
    void deveTransferirComTarifaProgressiva() {
        ServicoTransferencia servico = new ServicoTransferencia(repositorio, new TarifaProgressiva());
        double tarifaIsenta = servico.transferir("NE-10", "NE-20", 400.00);
        double tarifaIntermediaria = servico.transferir("NE-10", "NE-20", 1000.00);

        assertEquals(0.0, tarifaIsenta, 0.001);
        assertEquals(5.00, tarifaIntermediaria, 0.001);
        assertEquals(595.00, origem.getSaldoAtual(), 0.001);
        assertEquals(2400.00, destino.getSaldoAtual(), 0.001);
    }

    @Test
    void deveFalharAoTransferirParaMesmaContaOuSemFundos() {
        ServicoTransferencia servico = new ServicoTransferencia(repositorio, new TarifaFixa(5.00));

        assertThrows(OperacaoInvalidaException.class, () -> servico.transferir("NE-10", "NE-10", 100.00));
        assertThrows(FundosInsuficientesException.class, () -> servico.transferir("NE-10", "NE-20", 2600.00));
    }
}
