package br.com.novabanco;

public class ContaRendimento extends ContaBancaria {

    private final double taxaRendimentoMensal;

    public ContaRendimento(String codigoConta, Titular titular, double depositoInicial, double taxaRendimentoMensal) {
        super(codigoConta, titular, depositoInicial);
        if (taxaRendimentoMensal < 0) {
            throw new OperacaoInvalidaException("Taxa de rendimento nao pode ser negativa.");
        }
        this.taxaRendimentoMensal = taxaRendimentoMensal;
    }

    public ContaRendimento(String codigoConta, Titular titular, double depositoInicial) {
        this(codigoConta, titular, depositoInicial, 0.0065);
    }

    @Override
    public void processarCicloMensal() {
        if (getSaldoAtual() > 0) {
            double ganho = getSaldoAtual() * taxaRendimentoMensal;
            aplicarAjusteSaldo(ganho);
        }
    }

    public double getTaxaRendimentoMensal() {
        return taxaRendimentoMensal;
    }
}
