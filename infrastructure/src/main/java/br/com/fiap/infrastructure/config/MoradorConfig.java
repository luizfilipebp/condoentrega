package br.com.fiap.infrastructure.config;

import br.com.fiap.application.gateway.AlterarMoradorGateway;
import br.com.fiap.application.gateway.BuscarMoradorGateway;
import br.com.fiap.application.gateway.CadastrarMoradorGateway;
import br.com.fiap.application.usecaseimpl.AlterarMoradorUseCaseImpl;
import br.com.fiap.application.usecaseimpl.BuscarMoradorUseCaseImpl;
import br.com.fiap.application.usecaseimpl.CadastrarMoradorUseCaseImpl;
import br.com.fiap.usecase.morador.AlterarMoradorUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;
import br.com.fiap.usecase.morador.CadastrarMoradorUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MoradorConfig {

    @Bean
    AlterarMoradorUseCase AlterarMoradorUseCase(AlterarMoradorGateway alterarMoradorGateway, BuscarMoradorUseCase buscarMoradorUseCase) {
        return new AlterarMoradorUseCaseImpl(alterarMoradorGateway, buscarMoradorUseCase);
    }

    @Bean
    BuscarMoradorUseCase BuscarMoradorUseCase(BuscarMoradorGateway buscarMoradorGateway) {
        return new BuscarMoradorUseCaseImpl(buscarMoradorGateway);
    }

    @Bean
    CadastrarMoradorUseCase CadastrarMoradorUseCase(BuscarMoradorUseCase buscarMoradorUseCase, CadastrarMoradorGateway cadastrarMoradorGateway) {
        return new CadastrarMoradorUseCaseImpl(buscarMoradorUseCase, cadastrarMoradorGateway);
    }

}