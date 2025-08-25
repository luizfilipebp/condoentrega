package br.com.fiap.usecase.morador;

import br.com.fiap.core.model.Morador;

import java.util.List;

public interface BuscarMoradorPeloApartamentoUseCase {
    List<Morador> buscarMoradorPeloApartamento(String apartamento);
}
