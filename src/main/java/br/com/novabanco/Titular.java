package br.com.novabanco;

public record Titular(String nomeCompleto, String cpf) {

    public Titular {
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("O nome do titular nao pode ser vazio.");
        }
        if (cpf == null) {
            throw new IllegalArgumentException("O CPF deve ser informado.");
        }
        String apenasDigitos = cpf.replaceAll("\\D", "");
        if (apenasDigitos.length() != 11) {
            throw new IllegalArgumentException("CPF invalido: deve conter exatamente 11 digitos.");
        }
        nomeCompleto = nomeCompleto.trim();
        cpf = apenasDigitos;
    }

    public String cpfFormatado() {
        return "%s.%s.%s-%s".formatted(
                cpf.substring(0, 3),
                cpf.substring(3, 6),
                cpf.substring(6, 9),
                cpf.substring(9, 11)
        );
    }
}
