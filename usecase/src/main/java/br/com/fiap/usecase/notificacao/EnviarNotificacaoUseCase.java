package br.com.fiap.usecase.notificacao;

public interface EnviarNotificacaoUseCase {
    void enviarNotificacao(String mensagem, String emailDestinatario);
}
