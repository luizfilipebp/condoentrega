package br.com.fiap.infrastructure.service.gateway;

import br.com.fiap.application.gateway.BuscarMoradorGateway;
import br.com.fiap.core.model.Morador;
import br.com.fiap.infrastructure.mapper.MoradorMapper;
import br.com.fiap.infrastructure.repository.MoradorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class BuscarMoradorGatewayImpl implements BuscarMoradorGateway {

    private final MoradorRepository moradorRepository;

    @Override
    public Optional<Morador> buscarMoradorPorTelefone(String telefone) {
        return moradorRepository.findById(telefone)
                .map(MoradorMapper.INSTANCE::toMorador);
    }
}
