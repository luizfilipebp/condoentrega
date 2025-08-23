package br.com.fiap.infrastructure.dto;

public record MoradorPostReqBody (
        String telefone,
        String numeroApartamento,
        String nome,
        String senha
) {
}
