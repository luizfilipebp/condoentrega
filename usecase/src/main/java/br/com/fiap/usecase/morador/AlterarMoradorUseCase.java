package br.com.fiap.usecase.morador;

import br.com.fiap.core.model.Morador;

public interface AlterarMoradorUseCase {
    Morador alterarMorador(String tefoneCadastrado, Morador morador);
}
