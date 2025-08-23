package br.com.fiap.application.funcionario.usecaseimpl;

import br.com.fiap.application.funcionario.gateway.BuscarFuncionarioGateway;
import br.com.fiap.core.model.Funcionario;
import br.com.fiap.usecase.funcionario.BuscarFuncionarioUseCase;

import java.util.Optional;

public class BuscarFuncionarioUseCaseImpl implements BuscarFuncionarioUseCase {

    private final BuscarFuncionarioGateway gateway;

    public BuscarFuncionarioUseCaseImpl(BuscarFuncionarioGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public Optional<Funcionario> buscarFuncionarioPorLogin(String login) {
        return gateway.buscarFuncionarioPorLogin(Funcionario.validarLogin(login));
    }
}
