package br.com.novabanco.negocio;

import br.com.novabanco.OperacaoInvalidaException;

public class TarifaFixa implements RegraTarifa {

    private final double valorFixo;

    public TarifaFixa(double valorFixo) {
        if (valorFixo < 0) {
            throw new OperacaoInvalidaException("Tarifa fixa nao pode ser negativa.");
        }
        this.valorFixo = valorFixo;
    }

    @Override
    public double calcular(double valorTransferencia) {
        return valorFixo;
    }
}
