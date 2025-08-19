package br.com.fiap.usecase.morador;

import br.com.fiap.core.model.Morador;

import java.util.Optional;

public interface BuscarMoradorUseCase {
    Optional<Morador> buscarMoradorPorTelefone(String telefone);
}
