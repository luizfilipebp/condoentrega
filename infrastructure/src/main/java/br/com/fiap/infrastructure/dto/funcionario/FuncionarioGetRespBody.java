package br.com.fiap.infrastructure.dto.funcionario;

import br.com.fiap.core.model.enums.Cargo;

public record FuncionarioGetRespBody(
        String login,
        Cargo cargo,
        String nome
) {
}
