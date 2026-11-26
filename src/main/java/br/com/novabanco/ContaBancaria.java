package br.com.novabanco;

import java.util.Objects;

public abstract class ContaBancaria {

    private final String codigoConta;
    private final Titular titular;
    private double saldoAtual;

    protected ContaBancaria(String codigoConta, Titular titular, double depositoInicial) {
        if (codigoConta == null || codigoConta.isBlank()) {
            throw new OperacaoInvalidaException("Codigo da conta e obrigatorio.");
        }
        if (titular == null) {
            throw new OperacaoInvalidaException("Titular e obrigatorio.");
        }
        if (depositoInicial < 0) {
            throw new OperacaoInvalidaException("Deposito inicial nao pode ser negativo.");
        }
        this.codigoConta = codigoConta.trim();
        this.titular = titular;
        this.saldoAtual = depositoInicial;
    }

    public void creditar(double quantia) {
        validarValorPositivo(quantia, "deposito");
        this.saldoAtual += quantia;
    }

    public void debitar(double quantia) {
        validarValorPositivo(quantia, "saque");
        double disponivel = calcularLimiteDisponivel();
        if (quantia > disponivel) {
            throw new FundosInsuficientesException(disponivel, quantia);
        }
        this.saldoAtual -= quantia;
    }

    protected void aplicarAjusteSaldo(double delta) {
        this.saldoAtual += delta;
    }

    public double calcularLimiteDisponivel() {
        return saldoAtual;
    }

    public abstract void processarCicloMensal();

    protected void validarValorPositivo(double quantia, String tipoOperacao) {
        if (quantia <= 0 || Double.isNaN(quantia) || Double.isInfinite(quantia)) {
            throw new OperacaoInvalidaException(
                    "Valor invalido para %s: deve ser maior que zero.".formatted(tipoOperacao));
        }
    }

    public String getCodigoConta() {
        return codigoConta;
    }

    public Titular getTitular() {
        return titular;
    }

    public double getSaldoAtual() {
        return saldoAtual;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ContaBancaria outra)) return false;
        return Objects.equals(codigoConta, outra.codigoConta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoConta);
    }

    @Override
    public String toString() {
        return "%s[codigo=%s, titular=%s, saldo=R$ %.2f]".formatted(
                getClass().getSimpleName(), codigoConta, titular.nomeCompleto(), saldoAtual);
    }
}
