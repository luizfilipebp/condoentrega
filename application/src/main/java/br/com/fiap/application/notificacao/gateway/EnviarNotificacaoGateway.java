package br.com.fiap.application.notificacao.gateway;

public interface EnviarNotificacaoGateway {
    void enviarNotificacao(String mensagem, String emailDestinatario);
}
