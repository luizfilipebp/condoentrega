package br.com.fiap.infrastructure.dto.encomenda;

public record EncomendaPostReqBody(
       String codRastreio,
       String destinatario,
       String numeroApartamento,
       String descricao
) {
}
