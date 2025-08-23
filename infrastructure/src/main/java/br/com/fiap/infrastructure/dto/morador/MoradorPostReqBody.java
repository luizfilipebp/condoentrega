package br.com.fiap.infrastructure.dto.morador;

public record MoradorPostReqBody (
        String telefone,
        String numeroApartamento,
        String nome,
        String senha
) {
}
