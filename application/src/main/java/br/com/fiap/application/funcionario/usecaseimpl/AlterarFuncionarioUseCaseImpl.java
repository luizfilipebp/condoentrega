package br.com.fiap.application.funcionario.usecaseimpl;

import br.com.fiap.application.funcionario.exception.FuncionarioNaoCadastradoException;
import br.com.fiap.application.funcionario.gateway.AlterarFuncionarioGateway;
import br.com.fiap.core.model.Funcionario;
import br.com.fiap.usecase.funcionario.AlterarFuncionarioUseCase;
import br.com.fiap.usecase.funcionario.BuscarFuncionarioUseCase;

public class AlterarFuncionarioUseCaseImpl implements AlterarFuncionarioUseCase {

    private final AlterarFuncionarioGateway gateway;
    private final BuscarFuncionarioUseCase buscarFuncionarioUseCase;

    public AlterarFuncionarioUseCaseImpl(AlterarFuncionarioGateway gateway, BuscarFuncionarioUseCase buscarFuncionarioUseCase) {
        this.gateway = gateway;
        this.buscarFuncionarioUseCase = buscarFuncionarioUseCase;
    }

    @Override
    public Funcionario alterarFuncionario(String login, Funcionario morador) {
        buscarFuncionarioUseCase.buscarFuncionarioPorLogin(login).orElseThrow(() -> new FuncionarioNaoCadastradoException(
                "Funcionario não cadastrado com o login: " + login + ". Não é possível alterar os dados."
        ));

        return gateway.alterarFuncionario(login, morador);
    }
}
