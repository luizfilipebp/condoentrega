package br.com.fiap.infrastructure.entity;

import br.com.fiap.core.model.enums.Cargo;
import jakarta.persistence.*;
import lombok.Data;

@Table (name = "funcionarios")
@Data
@Entity
public class FuncionarioEntity {
    @Id
    @Column(name = "fun_login", nullable = false, unique = true)
    private String login;

    @Column(name = "fun_nome", nullable = false)
    private String nome;

    @Column(name = "fun_senha", nullable = false)
    private String senha;

    @Column(name = "fun_cargo", nullable = false)
    @Enumerated(EnumType.STRING)
    private Cargo cargo;
}
