package br.com.fiap.infrastructure.config;

import br.com.fiap.application.encomenda.gateway.BuscarEncomendaPeloCodGateway;
import br.com.fiap.application.encomenda.gateway.CadastrarEncomendaGateway;
import br.com.fiap.application.encomenda.gateway.EditarEncomendaGateway;
import br.com.fiap.application.encomenda.usecaseimpl.BaixarEncomendaUseCaseImpl;
import br.com.fiap.application.encomenda.usecaseimpl.BuscarEncomendaPeloCodUseCaseImpl;
import br.com.fiap.application.encomenda.usecaseimpl.CadastrarEncomendaUseCaseImpl;
import br.com.fiap.application.encomenda.usecaseimpl.EditarEncomendaUseCaseImpl;
import br.com.fiap.usecase.encomenda.BaixarEncomendaUseCase;
import br.com.fiap.usecase.encomenda.BuscarEncomendaPeloCodUseCase;
import br.com.fiap.usecase.encomenda.CadastrarEncomendaUseCase;
import br.com.fiap.usecase.encomenda.EditarEncomendaUseCase;
import br.com.fiap.usecase.entrega.CadastrarEntregaUseCase;
import br.com.fiap.usecase.funcionario.BuscarFuncionarioUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorPeloApartamentoUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;
import br.com.fiap.usecase.notificacao.EnviarNotificacaoUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EncomendaConfig {

    @Bean
    CadastrarEncomendaUseCase cadastrarEncomendaUseCase(CadastrarEncomendaGateway gateway, BuscarMoradorPeloApartamentoUseCase buscarMorador, BuscarEncomendaPeloCodUseCase buscarEncomenda, BuscarFuncionarioUseCase buscarFuncionario, EnviarNotificacaoUseCase enviarNotificacao) {
        return new CadastrarEncomendaUseCaseImpl(gateway, buscarMorador, buscarEncomenda, buscarFuncionario, enviarNotificacao);
    }

    @Bean
    BuscarEncomendaPeloCodUseCase buscarEncomendaPeloCodUseCase(BuscarEncomendaPeloCodGateway gateway) {
        return new BuscarEncomendaPeloCodUseCaseImpl(gateway);
    }


    @Bean
    BaixarEncomendaUseCase baixarEncomendaUseCase(BuscarEncomendaPeloCodUseCase buscarEncomendaPeloCod, EditarEncomendaUseCase editarEncomenda, BuscarFuncionarioUseCase buscarFuncionario, BuscarMoradorUseCase buscarMorador, CadastrarEntregaUseCase cadastrarEntrega) {
        return new BaixarEncomendaUseCaseImpl(buscarEncomendaPeloCod, editarEncomenda, buscarFuncionario, buscarMorador, cadastrarEntrega);
    }


    @Bean
    EditarEncomendaUseCase editarEncomendaUseCase(BuscarEncomendaPeloCodUseCase buscarEncomenda, EditarEncomendaGateway gateway) {
        return new EditarEncomendaUseCaseImpl(buscarEncomenda, gateway);
    }


}
