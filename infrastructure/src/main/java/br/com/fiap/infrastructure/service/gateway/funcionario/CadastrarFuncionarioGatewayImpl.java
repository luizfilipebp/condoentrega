package br.com.fiap.infrastructure.service.gateway.funcionario;

import br.com.fiap.application.funcionario.exception.FuncionarioJaCadastradoException;
import br.com.fiap.application.funcionario.gateway.CadastrarFuncionarioGateway;
import br.com.fiap.core.model.Funcionario;
import br.com.fiap.infrastructure.mapper.FuncionarioMapper;
import br.com.fiap.infrastructure.repository.FuncionarioRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CadastrarFuncionarioGatewayImpl implements CadastrarFuncionarioGateway {

    private final FuncionarioRepository repository;
    private final FuncionarioMapper mapper;

    @Override
    @Transactional
    public Funcionario cadastrarFuncionario(Funcionario funcionario) {
        repository.findById(funcionario.getLogin()).ifPresent(f -> {
            throw new FuncionarioJaCadastradoException("Funcionário já cadastrado com este login.");
        });
        return mapper.toFuncionario(repository.save(mapper.toFuncionarioEntity(funcionario)));
    }
}
