package br.com.fiap.application.funcionario.usecaseimpl;

import br.com.fiap.application.funcionario.exception.FuncionarioJaCadastradoException;
import br.com.fiap.application.funcionario.gateway.CadastrarFuncionarioGateway;
import br.com.fiap.core.model.Funcionario;
import br.com.fiap.usecase.funcionario.BuscarFuncionarioUseCase;
import br.com.fiap.usecase.funcionario.CadastrarFuncionarioUseCase;

public class CadastrarFuncionarioUseCaseImpl implements CadastrarFuncionarioUseCase {

    private final BuscarFuncionarioUseCase buscarFuncionarioUseCase;
    private final CadastrarFuncionarioGateway gateway;

    public CadastrarFuncionarioUseCaseImpl(BuscarFuncionarioUseCase buscarFuncionarioUseCase, CadastrarFuncionarioGateway gateway) {
        this.buscarFuncionarioUseCase = buscarFuncionarioUseCase;
        this.gateway = gateway;
    }

    @Override
    public Funcionario cadastrarFuncionario(Funcionario funcionario) {
        if (buscarFuncionarioUseCase.buscarFuncionarioPorLogin(funcionario.getLogin()).isPresent()) {
            throw new FuncionarioJaCadastradoException("Funcionario já cadastrado.");
        }

        return gateway.cadastrarFuncionario(funcionario);
    }
}
