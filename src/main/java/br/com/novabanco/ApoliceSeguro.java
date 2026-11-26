package br.com.novabanco;

public class ApoliceSeguro implements ItemTributavel {

    private final String numeroApolice;
    private final Titular segurado;
    private final double valorCobertura;
    private static final double TAXA_FIXA_BASE = 38.50;
    private static final double PERCENTUAL_COBERTURA = 0.002;

    public ApoliceSeguro(String numeroApolice, Titular segurado, double valorCobertura) {
        if (numeroApolice == null || numeroApolice.isBlank()) {
            throw new OperacaoInvalidaException("Numero da apolice e obrigatorio.");
        }
        if (segurado == null) {
            throw new OperacaoInvalidaException("Segurado e obrigatorio.");
        }
        if (valorCobertura <= 0) {
            throw new OperacaoInvalidaException("Valor da cobertura deve ser positivo.");
        }
        this.numeroApolice = numeroApolice.trim();
        this.segurado = segurado;
        this.valorCobertura = valorCobertura;
    }

    @Override
    public double calcularTributo() {
        return TAXA_FIXA_BASE + (valorCobertura * PERCENTUAL_COBERTURA);
    }

    public String getNumeroApolice() {
        return numeroApolice;
    }

    public Titular getSegurado() {
        return segurado;
    }

    public double getValorCobertura() {
        return valorCobertura;
    }
}
