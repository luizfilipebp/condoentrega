package br.com.fiap.infrastructure.dto.funcionario;

import br.com.fiap.core.model.enums.Cargo;

public record FuncionarioPatchReqBody(
        String login,
        String senha,
        String nome,
        Cargo cargo
) {
}
