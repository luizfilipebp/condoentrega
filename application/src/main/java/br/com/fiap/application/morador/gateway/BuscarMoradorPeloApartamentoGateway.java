package br.com.fiap.application.morador.gateway;

import br.com.fiap.core.model.Morador;

import java.util.List;

public interface BuscarMoradorPeloApartamentoGateway {
    List<Morador> buscarMoradorPeloApartamento(String apartamento);
}
