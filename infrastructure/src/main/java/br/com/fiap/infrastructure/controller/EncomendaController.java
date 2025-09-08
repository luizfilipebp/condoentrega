package br.com.fiap.infrastructure.controller;

import br.com.fiap.core.model.Encomenda;
import br.com.fiap.infrastructure.dto.encomenda.EncomendaPostReqBody;
import br.com.fiap.infrastructure.mapper.EncomendaMapper;
import br.com.fiap.usecase.encomenda.BaixarEncomendaUseCase;
import br.com.fiap.usecase.encomenda.CadastrarEncomendaUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/encomenda")
@AllArgsConstructor
public class EncomendaController {
    private final CadastrarEncomendaUseCase cadastrarEncomenda;
    private final BaixarEncomendaUseCase baixarEncomenda;
    private final EncomendaMapper mapper;

    @PostMapping("/cadastrar/{idPorteiro}")
    public ResponseEntity<Void> cadastrarEncomenda(
            @PathVariable String idPorteiro,
            @RequestBody EncomendaPostReqBody encomenda) {
        Encomenda saved = cadastrarEncomenda.cadastrar(mapper.toEncomenda(encomenda), idPorteiro);
        return ResponseEntity.created(criarUri(saved.getCodRastreio())).build();
    }


    @PostMapping("/baixar/{codRastreio}/{retirante}/{idPorteiro}")
    public ResponseEntity<Void> baixarEncomenda(
            @PathVariable String codRastreio,
            @PathVariable String retirante,
            @PathVariable String idPorteiro
    ) {
        baixarEncomenda.registrarRetirada(codRastreio, retirante, idPorteiro);
        return ResponseEntity.created(criarUri(codRastreio)).build();
    }



    private URI criarUri(String codRastreio) {
        return URI.create("/api/funcionario/" + codRastreio);
    }
}
