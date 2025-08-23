package br.com.fiap.application.morador.usecaseimpl;

import br.com.fiap.application.morador.exception.MoradorNaoCadastradoException;
import br.com.fiap.application.morador.gateway.AlterarMoradorGateway;
import br.com.fiap.core.model.Morador;
import br.com.fiap.usecase.morador.AlterarMoradorUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;

public class AlterarMoradorUseCaseImpl implements AlterarMoradorUseCase {

    private final AlterarMoradorGateway gateway;
    private final BuscarMoradorUseCase buscarMoradorUseCase;

    public AlterarMoradorUseCaseImpl(AlterarMoradorGateway gateway, BuscarMoradorUseCase buscarMoradorUseCase) {
        this.gateway = gateway;
        this.buscarMoradorUseCase = buscarMoradorUseCase;
    }

    @Override
    public Morador alterarMorador(String tefoneCadastrado, Morador morador) {
        buscarMoradorUseCase.buscarMoradorPorTelefone(tefoneCadastrado).orElseThrow(() -> new MoradorNaoCadastradoException(
                "Morador não cadastrado com o telefone: " + tefoneCadastrado + ". Não é possível alterar os dados."
        ));

        return gateway.alterarMorador(tefoneCadastrado, morador);
    }
}
