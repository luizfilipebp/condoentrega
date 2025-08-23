package br.com.fiap.usecase.funcionario;

import br.com.fiap.core.model.Funcionario;
import br.com.fiap.core.model.Morador;

import java.util.Optional;

public interface BuscarFuncionarioUseCase {
    Optional<Funcionario> buscarFuncionarioPorLogin(String login);
}
