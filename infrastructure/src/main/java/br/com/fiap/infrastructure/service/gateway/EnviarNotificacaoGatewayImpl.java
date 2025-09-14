package br.com.fiap.infrastructure.service.gateway;

import br.com.fiap.application.notificacao.gateway.EnviarNotificacaoGateway;
import org.springframework.stereotype.Service;

@Service
public class EnviarNotificacaoGatewayImpl implements EnviarNotificacaoGateway {
    @Override
    public void enviarNotificacao(String mensagem, String emailDestinatario) {
        // @TODO implementar envio de email
    }
}
