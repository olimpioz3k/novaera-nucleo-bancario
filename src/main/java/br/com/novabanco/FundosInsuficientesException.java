package br.com.novabanco;

public class FundosInsuficientesException extends RuntimeException {

    private final double disponivel;
    private final double solicitado;

    public FundosInsuficientesException(double disponivel, double solicitado) {
        super("Saldo insuficiente: disponivel R$ %.2f, solicitado R$ %.2f."
                .formatted(disponivel, solicitado));
        this.disponivel = disponivel;
        this.solicitado = solicitado;
    }

    public double getDisponivel() {
        return disponivel;
    }

    public double getSolicitado() {
        return solicitado;
    }
}
