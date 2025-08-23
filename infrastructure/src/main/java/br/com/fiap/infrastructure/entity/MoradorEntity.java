package br.com.fiap.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "moradores")
public class MoradorEntity {
    @Id
    @Column(name = "mor_telefone")
    private String telefone;

    @Column(name = "mor_numero_apartamento", nullable = false, length = 10)
    private String numeroApartamento;

    @Column(name = "mor_nome", nullable = false)
    private String nome;

    @Column(name = "mor_senha", nullable = false)
    private String senha;
}
