package br.com.fiap.infrastructure.service.gateway.funcionario;

import br.com.fiap.application.funcionario.exception.FuncionarioNaoCadastradoException;
import br.com.fiap.application.funcionario.gateway.AlterarFuncionarioGateway;
import br.com.fiap.core.model.Funcionario;
import br.com.fiap.infrastructure.mapper.FuncionarioMapper;
import br.com.fiap.infrastructure.repository.FuncionarioRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AlterarFuncionarioGatewayImpl implements AlterarFuncionarioGateway {

    private final FuncionarioRepository repository;
    private final FuncionarioMapper mapper;


    @Override
    @Transactional
    public Funcionario alterarFuncionario(String login, Funcionario funcionario) {
        repository.delete(repository.findById(login).orElseThrow(() -> new FuncionarioNaoCadastradoException("Funcionário não encontrado")));
        return mapper.toFuncionario(repository.save(mapper.toFuncionarioEntity(funcionario)));
    }
}
