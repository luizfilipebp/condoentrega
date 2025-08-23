package br.com.fiap.usecase.funcionario;

import br.com.fiap.core.model.Funcionario;

public interface AlterarFuncionarioUseCase {
    Funcionario alterarFuncionario(String login, Funcionario funcionario);
}
