package br.com.fiap.application.morador.usecaseimpl;

import br.com.fiap.application.morador.exception.MoradorJaCadastradoException;
import br.com.fiap.application.morador.gateway.CadastrarMoradorGateway;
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
        if (buscarMoradorUseCase.buscarMoradorPorEmail(morador.getEmail()).isPresent()) {
            throw new MoradorJaCadastradoException("Morador já cadastrado com o telefone: " + morador.getEmail());
        }

        return cadastrarMoradorGateway.cadastrarMorador(morador);
    }
}
