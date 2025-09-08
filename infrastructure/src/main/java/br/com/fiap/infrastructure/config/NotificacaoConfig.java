package br.com.fiap.infrastructure.config;

import br.com.fiap.application.notificacao.gateway.EnviarNotificacaoGateway;
import br.com.fiap.application.notificacao.usecaseimpl.EnviarNotificacaoUseCaseImpl;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;
import br.com.fiap.usecase.notificacao.EnviarNotificacaoUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificacaoConfig {
    @Bean
    EnviarNotificacaoUseCase enviarNotificacaoUseCase(EnviarNotificacaoGateway gateway, BuscarMoradorUseCase buscarMorador) {
        return new EnviarNotificacaoUseCaseImpl(gateway, buscarMorador);
    }
}
