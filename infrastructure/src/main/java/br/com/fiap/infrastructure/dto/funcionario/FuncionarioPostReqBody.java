package br.com.fiap.infrastructure.dto.funcionario;

import br.com.fiap.core.model.Cargo;

public record FuncionarioPostReqBody(
        String login,
        String senha,
        String nome,
        Cargo cargo
) {
}
