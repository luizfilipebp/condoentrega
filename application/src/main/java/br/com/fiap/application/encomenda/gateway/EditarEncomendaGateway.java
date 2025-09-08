package br.com.fiap.application.encomenda.gateway;

import br.com.fiap.core.model.Encomenda;

public interface EditarEncomendaGateway {
    Encomenda editarEncomenda(String codRastreio, Encomenda encomenda);
}
