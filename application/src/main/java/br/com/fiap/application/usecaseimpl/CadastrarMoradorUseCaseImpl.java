package br.com.fiap.application.usecaseimpl;

import br.com.fiap.application.exception.MoradorJaCadastradoException;
import br.com.fiap.application.gateway.CadastrarMoradorGateway;
import br.com.fiap.core.model.Morador;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;
import br.com.fiap.usecase.morador.CadastrarMoradorUseCase;

public class CadastrarMoradorUseCaseImpl implements CadastrarMoradorUseCase {

    private final BuscarMoradorUseCase buscarMoradorUseCase;
    private final CadastrarMoradorGateway cadastrarMoradorGateway;

    public CadastrarMoradorUseCaseImpl(BuscarMoradorUseCase buscarMoradorUseCase, CadastrarMoradorGateway cadastrarMoradorGateway) {
        this.buscarMoradorUseCase = buscarMoradorUseCase;
        this.cadastrarMoradorGateway = cadastrarMoradorGateway;
    }

    @Override
    public Morador cadastrarMorador(Morador morador) {
        if (buscarMoradorUseCase.buscarMoradorPorTelefone(morador.getTelefone()).isPresent()) {
            throw new MoradorJaCadastradoException("Morador já cadastrado com o telefone: " + morador.getTelefone());
        }

        return cadastrarMoradorGateway.cadastrarMorador(morador);
    }
}
