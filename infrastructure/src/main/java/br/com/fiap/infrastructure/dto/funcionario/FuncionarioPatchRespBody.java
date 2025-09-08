package br.com.fiap.infrastructure.dto.funcionario;

import br.com.fiap.core.model.enums.Cargo;

public record FuncionarioPatchRespBody(
        String login,
        String nome,
        Cargo cargo
) {
}
