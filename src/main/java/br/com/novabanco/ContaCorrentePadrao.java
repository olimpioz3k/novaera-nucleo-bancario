package br.com.novabanco;

public class ContaCorrentePadrao extends ContaBancaria implements ItemTributavel {

    private static final double TARIFA_MANUTENCAO = 14.90;
    private static final double ALIQUOTA_TRIBUTO = 0.015;

    private final double limiteCredito;

    public ContaCorrentePadrao(String codigoConta, Titular titular, double depositoInicial, double limiteCredito) {
        super(codigoConta, titular, depositoInicial);
        if (limiteCredito < 0) {
            throw new OperacaoInvalidaException("Limite de credito nao pode ser negativo.");
        }
        this.limiteCredito = limiteCredito;
    }

    @Override
    public double calcularLimiteDisponivel() {
        return getSaldoAtual() + limiteCredito;
    }

    @Override
    public void processarCicloMensal() {
        aplicarAjusteSaldo(-TARIFA_MANUTENCAO);
    }

    @Override
    public double calcularTributo() {
        return getSaldoAtual() > 0 ? getSaldoAtual() * ALIQUOTA_TRIBUTO : 0.0;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
}
