package br.com.fiap.infrastructure.service.gateway.morador;

import br.com.fiap.application.morador.gateway.BuscarMoradorPeloApartamentoGateway;
import br.com.fiap.core.model.Morador;
import br.com.fiap.infrastructure.mapper.MoradorMapper;
import br.com.fiap.infrastructure.repository.MoradorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BuscarMoradorPeloApartamentoGatewayImpl implements BuscarMoradorPeloApartamentoGateway {

    private final MoradorRepository repository;
    private final MoradorMapper mapper;

    @Override
    public List<Morador> buscarMoradorPeloApartamento(String apartamento) {
        return repository.findAllByNumeroApartamento(apartamento).stream().map(mapper::toMorador).toList();
    }
}
