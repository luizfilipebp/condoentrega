package br.com.fiap.application.encomenda.gateway;

import br.com.fiap.core.model.Encomenda;

import java.util.Optional;

public interface BuscarEncomendaPeloCodGateway {
    Optional<Encomenda> buscarEncomendaPeloCod(String cod);
}
