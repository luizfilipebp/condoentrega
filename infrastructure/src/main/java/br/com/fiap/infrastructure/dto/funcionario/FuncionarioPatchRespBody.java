package br.com.fiap.infrastructure.dto.funcionario;

import br.com.fiap.core.model.Cargo;

public record FuncionarioPatchRespBody(
        String login,
        String nome,
        Cargo cargo
) {
}
