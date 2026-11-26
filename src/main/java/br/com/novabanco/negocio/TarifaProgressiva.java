package br.com.novabanco.negocio;

public class TarifaProgressiva implements RegraTarifa {

    @Override
    public double calcular(double valorTransferencia) {
        if (valorTransferencia <= 500.0) {
            return 0.0;
        }
        if (valorTransferencia <= 2000.0) {
            return valorTransferencia * 0.005;
        }
        return valorTransferencia * 0.01;
    }
}
