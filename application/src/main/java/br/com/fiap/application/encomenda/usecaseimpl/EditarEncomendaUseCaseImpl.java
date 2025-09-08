package br.com.fiap.application.encomenda.usecaseimpl;

import br.com.fiap.application.encomenda.exception.EncomendaNaoCadastradaException;
import br.com.fiap.application.encomenda.gateway.EditarEncomendaGateway;
import br.com.fiap.core.model.Encomenda;
import br.com.fiap.usecase.encomenda.BuscarEncomendaPeloCodUseCase;
import br.com.fiap.usecase.encomenda.EditarEncomendaUseCase;

public class EditarEncomendaUseCaseImpl implements EditarEncomendaUseCase {

    private final BuscarEncomendaPeloCodUseCase buscarEncomenda;
    private final EditarEncomendaGateway gateway;

    public EditarEncomendaUseCaseImpl(BuscarEncomendaPeloCodUseCase buscarEncomenda, EditarEncomendaGateway gateway) {
        this.buscarEncomenda = buscarEncomenda;
        this.gateway = gateway;
    }


    @Override
    public Encomenda editar(String cooRastreamento, Encomenda encomenda) {
        buscarEncomenda.buscarEncomendaPeloCod(Encomenda.validarCodRastreio(cooRastreamento)).orElseThrow(() -> new EncomendaNaoCadastradaException("Encomenda não cadastrada: " + cooRastreamento));
        return gateway.editarEncomenda(cooRastreamento, encomenda) ;
    }
}
