package br.com.fiap.application.morador.usecaseimpl;

import br.com.fiap.application.morador.gateway.BuscarMoradorPeloApartamentoGateway;
import br.com.fiap.core.model.Morador;
import br.com.fiap.usecase.morador.BuscarMoradorPeloApartamentoUseCase;

import java.util.List;

public class BuscarMoradorPeloApartamentoUseCaseImpl implements BuscarMoradorPeloApartamentoUseCase {
    private final BuscarMoradorPeloApartamentoGateway gateway;

    public BuscarMoradorPeloApartamentoUseCaseImpl(BuscarMoradorPeloApartamentoGateway gateway) {
        this.gateway = gateway;
    }


    @Override
    public List<Morador> buscarMoradorPeloApartamento(String apartamento) {
        return gateway.buscarMoradorPeloApartamento(Morador.validarApartamento(apartamento));
    }
}
