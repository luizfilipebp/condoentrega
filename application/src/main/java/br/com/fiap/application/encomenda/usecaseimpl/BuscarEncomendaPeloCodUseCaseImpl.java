package br.com.fiap.application.encomenda.usecaseimpl;

import br.com.fiap.application.encomenda.gateway.BuscarEncomendaPeloCodGateway;
import br.com.fiap.core.model.Encomenda;
import br.com.fiap.usecase.encomenda.BuscarEncomendaPeloCodUseCase;

import java.util.Optional;

public class BuscarEncomendaPeloCodUseCaseImpl implements BuscarEncomendaPeloCodUseCase {

    private final BuscarEncomendaPeloCodGateway gateway;

    public BuscarEncomendaPeloCodUseCaseImpl(BuscarEncomendaPeloCodGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public Optional<Encomenda> buscarEncomendaPeloCod(String codRastreamento) {
        return gateway.buscarEncomendaPeloCod(Encomenda.validarCodRastreio(codRastreamento));
    }
}
