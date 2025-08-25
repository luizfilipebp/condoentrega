package br.com.fiap.infrastructure.config;

import br.com.fiap.application.encomenda.gateway.BuscarEncomendaPeloCodGateway;
import br.com.fiap.application.encomenda.gateway.CadastrarEncomendaGateway;
import br.com.fiap.application.encomenda.usecaseimpl.BuscarEncomendaPeloCodUseCaseImpl;
import br.com.fiap.application.encomenda.usecaseimpl.CadastrarEncomendaUseCaseImpl;
import br.com.fiap.usecase.encomenda.BuscarEncomendaPeloCodUseCase;
import br.com.fiap.usecase.encomenda.CadastrarEncomendaUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorPeloApartamentoUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EncomendaConfig {

    @Bean
    CadastrarEncomendaUseCase cadastrarEncomendaUseCase(CadastrarEncomendaGateway gateway, BuscarMoradorPeloApartamentoUseCase buscarMorador, BuscarEncomendaPeloCodUseCase buscarEncomenda) {
        return new CadastrarEncomendaUseCaseImpl(gateway, buscarMorador, buscarEncomenda);
    }

    @Bean
    BuscarEncomendaPeloCodUseCase buscarEncomendaPeloCodUseCase(BuscarEncomendaPeloCodGateway gateway) {
        return new BuscarEncomendaPeloCodUseCaseImpl(gateway);
    }
}
