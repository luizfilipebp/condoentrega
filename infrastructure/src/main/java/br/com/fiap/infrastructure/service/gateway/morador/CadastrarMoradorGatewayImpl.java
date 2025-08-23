package br.com.fiap.infrastructure.service.gateway.morador;

import br.com.fiap.application.morador.gateway.CadastrarMoradorGateway;
import br.com.fiap.core.model.Morador;
import br.com.fiap.infrastructure.mapper.MoradorMapper;
import br.com.fiap.infrastructure.repository.MoradorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class CadastrarMoradorGatewayImpl implements CadastrarMoradorGateway {

    private final MoradorRepository moradorRepository;

    @Override
    public Morador cadastrarMorador(Morador morador) {
        return MoradorMapper.INSTANCE.toMorador(moradorRepository.save(MoradorMapper.INSTANCE.toMoradorEntity(morador)));
    }
}