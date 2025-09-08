package br.com.fiap.application.entrega.usecaseimpl;

import br.com.fiap.application.entrega.gateway.CadastrarEntregaGateway;
import br.com.fiap.core.model.Entrega;
import br.com.fiap.usecase.entrega.CadastrarEntregaUseCase;

public class CadastrarEntregaUseCaseImpl implements CadastrarEntregaUseCase {

    private final CadastrarEntregaGateway gateway;

    public CadastrarEntregaUseCaseImpl(CadastrarEntregaGateway gateway) {
        this.gateway = gateway;
    }


    @Override
    public Entrega cadastrarEntrega(Entrega entrega) {
        return gateway.cadastrarEntrega(entrega);
    }
}
