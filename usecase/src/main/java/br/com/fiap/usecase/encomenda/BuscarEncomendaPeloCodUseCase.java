package br.com.fiap.usecase.encomenda;

import br.com.fiap.core.model.Encomenda;

import java.util.Optional;

public interface BuscarEncomendaPeloCodUseCase {
    Optional<Encomenda> buscarEncomendaPeloCod(String codRastreamento);
}
