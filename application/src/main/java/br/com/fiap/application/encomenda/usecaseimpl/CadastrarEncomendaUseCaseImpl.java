package br.com.fiap.application.encomenda.usecaseimpl;

import br.com.fiap.application.encomenda.exception.ApartamentoNaoCadastradoException;
import br.com.fiap.application.encomenda.exception.EncomendaJaCadastradaException;
import br.com.fiap.application.encomenda.gateway.CadastrarEncomendaGateway;
import br.com.fiap.application.funcionario.exception.FuncionarioNaoCadastradoException;
import br.com.fiap.core.model.Encomenda;
import br.com.fiap.core.model.Morador;
import br.com.fiap.usecase.encomenda.BuscarEncomendaPeloCodUseCase;
import br.com.fiap.usecase.encomenda.CadastrarEncomendaUseCase;
import br.com.fiap.usecase.funcionario.BuscarFuncionarioUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorPeloApartamentoUseCase;
import br.com.fiap.usecase.notificacao.EnviarNotificacaoUseCase;

import java.util.List;

public class CadastrarEncomendaUseCaseImpl implements CadastrarEncomendaUseCase {

    private final CadastrarEncomendaGateway gateway;
    private final BuscarMoradorPeloApartamentoUseCase buscarMorador;
    private final BuscarEncomendaPeloCodUseCase buscarEncomenda;
    private final BuscarFuncionarioUseCase buscarFuncionario;
    private final EnviarNotificacaoUseCase enviarNotificacao;

    public CadastrarEncomendaUseCaseImpl(CadastrarEncomendaGateway gateway, BuscarMoradorPeloApartamentoUseCase buscarMorador, BuscarEncomendaPeloCodUseCase buscarEncomenda, BuscarFuncionarioUseCase buscarFuncionario, EnviarNotificacaoUseCase enviarNotificacao) {
        this.gateway = gateway;
        this.buscarMorador = buscarMorador;
        this.buscarEncomenda = buscarEncomenda;
        this.buscarFuncionario = buscarFuncionario;
        this.enviarNotificacao = enviarNotificacao;
    }


    @Override
    public Encomenda cadastrar(Encomenda encomenda, String idPorteiro) {
        // verificar se o porteiro existe
        buscarFuncionario.buscarFuncionarioPorLogin(idPorteiro).orElseThrow(() -> new FuncionarioNaoCadastradoException("Porteiro não encontrado: " + idPorteiro));


        if (buscarEncomenda.buscarEncomendaPeloCod(encomenda.getCodRastreio()).isPresent()) {
            throw new EncomendaJaCadastradaException("Código de rastreamento já cadastrado: " + encomenda.getCodRastreio());
        }

        List<Morador> moradors = buscarMorador.buscarMoradorPeloApartamento(encomenda.getNumeroApartamento());

        if (moradors.isEmpty()) {
            throw new ApartamentoNaoCadastradoException("Apartamento não encontrado: " + encomenda.getNumeroApartamento());
        }

        moradors.stream().filter(morador -> morador.getEmail() != null && !morador.getEmail().isBlank())
                .forEach(morador -> {
                    enviarNotificacao.enviarNotificacao("Sua encomenda de código " + encomenda.getCodRastreio() + " está disponível para retirada na portaria.", morador.getEmail());
                });

        return gateway.cadastrarEncomenda(encomenda);
    }
}
