package br.com.fiap.application.encomenda.usecaseimpl;

import br.com.fiap.application.encomenda.exception.ApartamentoNaoCadastradoException;
import br.com.fiap.application.encomenda.exception.EncomendaJaCadastradaException;
import br.com.fiap.application.encomenda.gateway.CadastrarEncomendaGateway;
import br.com.fiap.core.model.Encomenda;
import br.com.fiap.usecase.encomenda.BuscarEncomendaPeloCodUseCase;
import br.com.fiap.usecase.encomenda.CadastrarEncomendaUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorPeloApartamentoUseCase;

public class CadastrarEncomendaUseCaseImpl implements CadastrarEncomendaUseCase {

    private final CadastrarEncomendaGateway gateway;
    private final BuscarMoradorPeloApartamentoUseCase buscarMorador;
    private final BuscarEncomendaPeloCodUseCase buscarEncomenda;

    public CadastrarEncomendaUseCaseImpl(CadastrarEncomendaGateway gateway, BuscarMoradorPeloApartamentoUseCase buscarMorador, BuscarEncomendaPeloCodUseCase buscarEncomenda) {
        this.gateway = gateway;
        this.buscarMorador = buscarMorador;
        this.buscarEncomenda = buscarEncomenda;
    }


    @Override
    public Encomenda cadastrar(Encomenda encomenda) {

        if (buscarEncomenda.buscarEncomendaPeloCod(encomenda.getCodRastreio()).isPresent()) {
            throw new EncomendaJaCadastradaException("Código de rastreamento já cadastrado: " + encomenda.getCodRastreio());
        }

        if (buscarMorador.buscarMoradorPeloApartamento(encomenda.getNumeroApartamento()).isEmpty()) {
            throw new ApartamentoNaoCadastradoException("Apartamento não encontrado: " + encomenda.getNumeroApartamento());
        }

        return gateway.cadastrarEncomenda(encomenda);
    }
}
