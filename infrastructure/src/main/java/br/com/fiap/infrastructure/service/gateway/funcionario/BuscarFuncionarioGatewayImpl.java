package br.com.fiap.infrastructure.service.gateway.funcionario;

import br.com.fiap.application.funcionario.gateway.BuscarFuncionarioGateway;
import br.com.fiap.core.model.Funcionario;
import br.com.fiap.infrastructure.mapper.FuncionarioMapper;
import br.com.fiap.infrastructure.repository.FuncionarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class BuscarFuncionarioGatewayImpl implements BuscarFuncionarioGateway {


    private final FuncionarioRepository funcionarioRepository;
    private final FuncionarioMapper funcionarioMapper;

    @Override
    public Optional<Funcionario> buscarFuncionarioPorLogin(String login) {
        return funcionarioRepository.findById(login).map(funcionarioMapper::toFuncionario);
    }
}
