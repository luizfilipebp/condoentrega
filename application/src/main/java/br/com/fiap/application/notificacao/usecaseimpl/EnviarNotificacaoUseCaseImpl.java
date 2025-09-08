package br.com.fiap.application.notificacao.usecaseimpl;

import br.com.fiap.application.notificacao.gateway.EnviarNotificacaoGateway;
import br.com.fiap.core.exception.EmailInvalidoException;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;
import br.com.fiap.usecase.notificacao.EnviarNotificacaoUseCase;

public class EnviarNotificacaoUseCaseImpl implements EnviarNotificacaoUseCase {


    private final EnviarNotificacaoGateway gateway;
    private final BuscarMoradorUseCase buscarMorador;

    public EnviarNotificacaoUseCaseImpl(EnviarNotificacaoGateway gateway, BuscarMoradorUseCase buscarMorador) {
        this.gateway = gateway;
        this.buscarMorador = buscarMorador;
    }


    @Override
    public void enviarNotificacao(String mensagem, String emailDestinatario) {
        buscarMorador.buscarMoradorPorEmail(emailDestinatario)
            .orElseThrow(() -> new EmailInvalidoException("Morador com email " + emailDestinatario + " não encontrado."));

        gateway.enviarNotificacao(mensagem, emailDestinatario);
    }
}
