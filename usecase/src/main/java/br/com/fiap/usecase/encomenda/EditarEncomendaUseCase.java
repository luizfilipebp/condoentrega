package br.com.fiap.usecase.encomenda;

import br.com.fiap.core.model.Encomenda;

public interface EditarEncomendaUseCase {
    Encomenda editar(String cooRastreamento, Encomenda encomenda);
}
