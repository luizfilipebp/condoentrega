package br.com.fiap.application.funcionario.gateway;

import br.com.fiap.core.model.Funcionario;

public interface AlterarFuncionarioGateway {
    Funcionario alterarFuncionario(String login, Funcionario funcionario);
}
