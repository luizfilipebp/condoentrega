package br.com.fiap.infrastructure.service.gateway.encomenda;

import br.com.fiap.application.encomenda.gateway.CadastrarEncomendaGateway;
import br.com.fiap.core.model.Encomenda;
import br.com.fiap.infrastructure.repository.EncomendaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CadastrarEncomendaGatewayImpl implements CadastrarEncomendaGateway {


    private final EncomendaRepository repository;



    @Override
    public Encomenda cadastrarEncomenda(Encomenda encomenda) {




        return null;
    }
}
