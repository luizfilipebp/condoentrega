package br.com.fiap.application.funcionario.gateway;

import br.com.fiap.core.model.Funcionario;

import java.util.Optional;

public interface BuscarFuncionarioGateway {
    Optional<Funcionario> buscarFuncionarioPorLogin(String login);
}
