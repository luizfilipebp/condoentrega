package br.com.fiap.infrastructure.service.gateway.encomenda;

import br.com.fiap.application.encomenda.gateway.BuscarEncomendaPeloCodGateway;
import br.com.fiap.core.model.Encomenda;
import br.com.fiap.infrastructure.mapper.EncomendaMapper;
import br.com.fiap.infrastructure.repository.EncomendaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class BuscarEncomendaPeloCodGatewayImpl implements BuscarEncomendaPeloCodGateway {

    private final EncomendaRepository repository;
    private final EncomendaMapper mapper;

    @Override
    public Optional<Encomenda> buscarEncomendaPeloCod(String cod) {
      return repository.findById(cod).map(mapper::toEncomenda);
    }
}
