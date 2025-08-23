package br.com.fiap.infrastructure.dto.morador;

public record MoradorGetRespBody(
        String telefone,
        String numeroApartamento,
        String nome
) {
}
