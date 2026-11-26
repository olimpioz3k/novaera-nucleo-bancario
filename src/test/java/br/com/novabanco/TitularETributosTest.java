package br.com.novabanco;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TitularETributosTest {

    @Test
    void deveNormalizarEFormatarCpfNoRecordTitular() {
        Titular titular = new Titular("  Camila Ferreira ", "555.222.333-99");
        assertEquals("Camila Ferreira", titular.nomeCompleto());
        assertEquals("55522233399", titular.cpf());
        assertEquals("555.222.333-99", titular.cpfFormatado());
    }

    @Test
    void deveRecusarCpfComTamanhoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new Titular("Joao", "12345"));
    }

    @Test
    void deveSomarTributosDeContasEApolices() {
        Titular titular = new Titular("Mariana Costa", "41287654321");
        ContaCorrentePadrao cc = new ContaCorrentePadrao("NE-1010", titular, 2000.00, 500.00);
        ApoliceSeguro apolice = new ApoliceSeguro("AP-100", titular, 50000.00);

        ApuradorTributos apurador = new ApuradorTributos();
        apurador.registrar(cc);
        apurador.registrar(apolice);

        // 2000 * 0.015 = 30.00 ; 38.50 + (50000 * 0.002 = 100.00) = 138.50 ; total = 168.50
        assertEquals(168.50, apurador.getTotalApurado(), 0.001);
    }
}
