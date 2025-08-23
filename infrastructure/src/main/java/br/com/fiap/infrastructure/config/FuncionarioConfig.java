package br.com.fiap.infrastructure.config;

import br.com.fiap.application.funcionario.gateway.AlterarFuncionarioGateway;
import br.com.fiap.application.funcionario.gateway.BuscarFuncionarioGateway;
import br.com.fiap.application.funcionario.gateway.CadastrarFuncionarioGateway;
import br.com.fiap.application.funcionario.usecaseimpl.AlterarFuncionarioUseCaseImpl;
import br.com.fiap.application.funcionario.usecaseimpl.BuscarFuncionarioUseCaseImpl;
import br.com.fiap.application.funcionario.usecaseimpl.CadastrarFuncionarioUseCaseImpl;
import br.com.fiap.usecase.funcionario.AlterarFuncionarioUseCase;
import br.com.fiap.usecase.funcionario.BuscarFuncionarioUseCase;
import br.com.fiap.usecase.funcionario.CadastrarFuncionarioUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FuncionarioConfig {

    @Bean
    AlterarFuncionarioUseCase alterarFuncionarioUseCase(AlterarFuncionarioGateway gateway, BuscarFuncionarioUseCase buscarFuncionarioUseCase) {
        return new AlterarFuncionarioUseCaseImpl(gateway, buscarFuncionarioUseCase);
    }

    @Bean
    BuscarFuncionarioUseCase buscarFuncionarioUseCase(BuscarFuncionarioGateway gateway) {
        return new BuscarFuncionarioUseCaseImpl(gateway);
    }

    @Bean
    CadastrarFuncionarioUseCase cadastrarFuncionarioUseCase(BuscarFuncionarioUseCase buscarFuncionarioUseCase, CadastrarFuncionarioGateway gateway) {
        return new CadastrarFuncionarioUseCaseImpl(buscarFuncionarioUseCase, gateway);
    }
}
