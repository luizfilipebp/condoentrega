package br.com.fiap.infrastructure.controller;

import br.com.fiap.core.model.Encomenda;
import br.com.fiap.infrastructure.dto.encomenda.EncomendaPostReqBody;
import br.com.fiap.infrastructure.mapper.EncomendaMapper;
import br.com.fiap.usecase.encomenda.CadastrarEncomendaUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/encomenda")
@AllArgsConstructor
public class EncomendaController {
    private final CadastrarEncomendaUseCase cadastrarEncomenda;
    private final EncomendaMapper mapper;

    @PostMapping
    public ResponseEntity<Void> cadastrarEncomenda(@RequestBody EncomendaPostReqBody encomenda) {
        Encomenda saved = cadastrarEncomenda.cadastrar(mapper.toEncomenda(encomenda));
        return ResponseEntity.created(criarUri(saved.getCodRastreio())).build();
    }

    private URI criarUri(String codRastreio) {
        return URI.create("/api/funcionario/" + codRastreio);
    }
}
