package br.com.fiap.infrastructure.dto.morador;

public record MoradorPatchRespBody(
        String telefone,
        String numeroApartamento,
        String nome
) {
}
