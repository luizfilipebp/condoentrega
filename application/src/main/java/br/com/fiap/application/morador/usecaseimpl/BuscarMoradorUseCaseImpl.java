package br.com.fiap.application.morador.usecaseimpl;

import br.com.fiap.application.morador.gateway.BuscarMoradorGateway;
import br.com.fiap.core.model.Morador;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;

import java.util.Optional;

public class BuscarMoradorUseCaseImpl implements BuscarMoradorUseCase {

    private final BuscarMoradorGateway gateway;

    public BuscarMoradorUseCaseImpl(BuscarMoradorGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public Optional<Morador> buscarMoradorPorTelefone(String telefone) {
        return gateway.buscarMoradorPorTelefone(Morador.validarTelefone(telefone));
    }
}
