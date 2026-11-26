package br.com.novabanco.negocio;

@FunctionalInterface
public interface RegraTarifa {

    double calcular(double valorTransferencia);
}
