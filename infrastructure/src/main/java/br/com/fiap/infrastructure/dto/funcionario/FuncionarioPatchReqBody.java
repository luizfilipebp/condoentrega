package br.com.fiap.infrastructure.dto.funcionario;

import br.com.fiap.core.model.Cargo;

public record FuncionarioPatchReqBody(
        String login,
        String senha,
        String nome,
        Cargo cargo
) {
}
