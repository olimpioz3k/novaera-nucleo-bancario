package br.com.novabanco;

import java.time.LocalDateTime;

public record Movimentacao(
        String codigoConta,
        CategoriaMovimento categoria,
        double valor,
        String descricao,
        LocalDateTime momento
) {
    public static Movimentacao agora(String codigoConta, CategoriaMovimento categoria, double valor, String descricao) {
        return new Movimentacao(codigoConta, categoria, valor, descricao, LocalDateTime.now());
    }
}
