package br.com.fiap.infrastructure.service.gateway;

import br.com.fiap.application.exception.MoradorNaoCadastradoException;
import br.com.fiap.application.gateway.AlterarMoradorGateway;
import br.com.fiap.core.model.Morador;
import br.com.fiap.infrastructure.entity.MoradorEntity;
import br.com.fiap.infrastructure.mapper.MoradorMapper;
import br.com.fiap.infrastructure.repository.MoradorRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AlterarMoradorGatewayImpl implements AlterarMoradorGateway {

    private final MoradorRepository moradorRepository;


    @Override
    @Transactional
    public Morador alterarMorador(String tefoneCadastrado, Morador morador) {

        moradorRepository.delete(moradorRepository.findById(tefoneCadastrado)
                .orElseThrow(() -> new MoradorNaoCadastradoException("Morador não encontrado com o telefone: " + tefoneCadastrado)));

        return MoradorMapper.INSTANCE.toMorador(moradorRepository.save(MoradorMapper.INSTANCE.toMoradorEntity(morador)));
    }
}
