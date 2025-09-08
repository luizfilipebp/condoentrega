package br.com.fiap.usecase.encomenda;

import br.com.fiap.core.model.Encomenda;

public interface BaixarEncomendaUseCase {
    Encomenda registrarRetirada(String codRastreamento, String retirante, String responsavelPelaEntrega);
}
