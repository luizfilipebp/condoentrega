package br.com.fiap.infrastructure.config;

import br.com.fiap.application.entrega.gateway.CadastrarEntregaGateway;
import br.com.fiap.application.entrega.usecaseimpl.CadastrarEntregaUseCaseImpl;
import br.com.fiap.usecase.entrega.CadastrarEntregaUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EntregaConfig {

    @Bean
    CadastrarEntregaUseCase cadastrarEntregaUseCase(CadastrarEntregaGateway gateway) {
        return new CadastrarEntregaUseCaseImpl(gateway);
    }
}
