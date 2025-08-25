package br.com.fiap.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ENCOMENDA")
public class EncomendaEntity {
    @Id
    @Column(name = "ENC_COD_RASTREIO")
    private String codRastreio;

    @Column(name = "ENC_DESTINATARIO")
    private String destinatario;

    @Column(name = "ENC_NUM_APTO")
    private String numeroApartamento;

    @Column(name = "ENC_DESCRICAO")
    private String descricao;
}
