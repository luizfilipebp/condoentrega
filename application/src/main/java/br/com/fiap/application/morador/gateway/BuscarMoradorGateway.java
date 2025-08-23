package br.com.fiap.application.morador.gateway;

import br.com.fiap.core.model.Morador;

import java.util.Optional;

public interface BuscarMoradorGateway {
    Optional<Morador> buscarMoradorPorTelefone(String telefone);
}
