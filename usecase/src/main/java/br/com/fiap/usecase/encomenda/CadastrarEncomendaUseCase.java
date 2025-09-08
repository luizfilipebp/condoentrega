package br.com.fiap.usecase.encomenda;

import br.com.fiap.core.model.Encomenda;

public interface CadastrarEncomendaUseCase {
    Encomenda cadastrar(Encomenda encomenda, String idPorteiro);
}
