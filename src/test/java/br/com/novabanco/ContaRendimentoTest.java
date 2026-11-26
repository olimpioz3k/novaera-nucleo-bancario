package br.com.novabanco;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContaRendimentoTest {

    @Test
    void deveAplicarRendimentoMensalCorretamente() {
        Titular pedro = new Titular("Pedro Henrique", "98712345600");
        ContaRendimento conta = new ContaRendimento("NE-2001", pedro, 2000.00, 0.01);

        conta.processarCicloMensal();

        assertEquals(2020.00, conta.getSaldoAtual(), 0.001);
    }

    @Test
    void naoDevePermitirSaqueSemSaldoDisponivel() {
        Titular pedro = new Titular("Pedro Henrique", "98712345600");
        ContaRendimento conta = new ContaRendimento("NE-2002", pedro, 300.00);

        assertThrows(FundosInsuficientesException.class, () -> conta.debitar(301.00));
    }

    @Test
    void deveConsiderarContasIguaisPeloCodigo() {
        Titular pedro = new Titular("Pedro Henrique", "98712345600");
        ContaRendimento c1 = new ContaRendimento("NE-2003", pedro, 100.00);
        ContaRendimento c2 = new ContaRendimento("NE-2003", pedro, 900.00);

        assertEquals(c1, c2);
        assertEquals(c1.hashCode(), c2.hashCode());
    }
}
