package br.com.fiap.application.encomenda.usecaseimpl;

import br.com.fiap.application.encomenda.exception.EncomendaNaoCadastradaException;
import br.com.fiap.application.funcionario.exception.FuncionarioNaoCadastradoException;
import br.com.fiap.application.morador.exception.MoradorNaoCadastradoException;
import br.com.fiap.core.model.Encomenda;
import br.com.fiap.core.model.Entrega;
import br.com.fiap.usecase.encomenda.BaixarEncomendaUseCase;
import br.com.fiap.usecase.encomenda.BuscarEncomendaPeloCodUseCase;
import br.com.fiap.usecase.entrega.CadastrarEntregaUseCase;
import br.com.fiap.usecase.encomenda.EditarEncomendaUseCase;
import br.com.fiap.usecase.funcionario.BuscarFuncionarioUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;

public class BaixarEncomendaUseCaseImpl implements BaixarEncomendaUseCase {

    private final BuscarEncomendaPeloCodUseCase buscarEncomendaPeloCod;
    private final EditarEncomendaUseCase editarEncomenda;
    private final BuscarFuncionarioUseCase buscarFuncionario;
    private final BuscarMoradorUseCase buscarMorador;
    private final CadastrarEntregaUseCase cadastrarEntrega;

    public BaixarEncomendaUseCaseImpl(BuscarEncomendaPeloCodUseCase buscarEncomendaPeloCod, EditarEncomendaUseCase editarEncomenda, BuscarFuncionarioUseCase buscarFuncionario, BuscarMoradorUseCase buscarMorador, CadastrarEntregaUseCase cadastrarEntrega) {
        this.buscarEncomendaPeloCod = buscarEncomendaPeloCod;
        this.editarEncomenda = editarEncomenda;
        this.buscarFuncionario = buscarFuncionario;
        this.buscarMorador = buscarMorador;
        this.cadastrarEntrega = cadastrarEntrega;
    }

    @Override
    public Encomenda registrarRetirada(String codRastreamento, String retirante, String responsavelPelaEntrega) {
        validarFuncionario(responsavelPelaEntrega);
        validarMorador(retirante);

        Encomenda encomenda = buscarEncomenda(codRastreamento);
        encomenda.realizarEntrega();

        registrarEntrega(encomenda, retirante, responsavelPelaEntrega);

        return editarEncomenda.editar(codRastreamento, encomenda);
    }

    private void validarFuncionario(String responsavelPelaEntrega) {
        if (isNullOrBlank(responsavelPelaEntrega)) {
            throw new FuncionarioNaoCadastradoException("Responsável pela entrega inválido");
        }

        buscarFuncionario.buscarFuncionarioPorLogin(responsavelPelaEntrega).orElseThrow(() -> new FuncionarioNaoCadastradoException("Responsável pela entrega não encontrado: " + responsavelPelaEntrega));
    }

    private void validarMorador(String retirante) {
        if (isNullOrBlank(retirante)) {
            throw new MoradorNaoCadastradoException("Retirante inválido");
        }

        buscarMorador.buscarMoradorPorEmail(retirante).orElseThrow(() -> new MoradorNaoCadastradoException("Retirante não encontrado: " + retirante));
    }

    private Encomenda buscarEncomenda(String codRastreamento) {
        return buscarEncomendaPeloCod.buscarEncomendaPeloCod(Encomenda.validarCodRastreio(codRastreamento)).orElseThrow(() -> new EncomendaNaoCadastradaException(codRastreamento));
    }

    private void registrarEntrega(Encomenda encomenda, String retirante, String responsavelPelaEntrega) {
        cadastrarEntrega.cadastrarEntrega(new Entrega(encomenda.getCodRastreio(), retirante, responsavelPelaEntrega));
    }

    private boolean isNullOrBlank(String value) {
        return value == null || value.isBlank();
    }
}