package br.com.fiap.infrastructure.service.gateway.encomenda;

import br.com.fiap.application.encomenda.gateway.EditarEncomendaGateway;
import br.com.fiap.core.model.Encomenda;
import org.springframework.stereotype.Service;

@Service
public class EditarEncomendaGatewayImpl implements EditarEncomendaGateway {
    @Override
    public Encomenda editarEncomenda(String codRastreio, Encomenda encomenda) {
        // @TODO implementar edição de encomenda
        return null;
    }
}
