package br.com.fiap.application.morador.gateway;

import br.com.fiap.core.model.Morador;

public interface AlterarMoradorGateway {
    Morador alterarMorador(String tefoneCadastrado, Morador morador);
}
