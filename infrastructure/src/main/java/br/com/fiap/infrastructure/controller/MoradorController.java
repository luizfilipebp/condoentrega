package br.com.fiap.infrastructure.controller;

import br.com.fiap.infrastructure.dto.morador.MoradorGetRespBody;
import br.com.fiap.infrastructure.dto.morador.MoradorPatchRespBody;
import br.com.fiap.infrastructure.dto.morador.MoradorPostReqBody;
import br.com.fiap.infrastructure.mapper.MoradorMapper;
import br.com.fiap.usecase.morador.AlterarMoradorUseCase;
import br.com.fiap.usecase.morador.BuscarMoradorUseCase;
import br.com.fiap.usecase.morador.CadastrarMoradorUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/funcionario")
@RequiredArgsConstructor
public class MoradorController {

    private final AlterarMoradorUseCase alterarMoradorUseCase;
    private final CadastrarMoradorUseCase cadastrarMoradorUseCase;
    private final BuscarMoradorUseCase buscarMoradorUseCase;
    private final MoradorMapper moradorMapper;

    @GetMapping
    public ResponseEntity<MoradorGetRespBody> buscarMorador(@RequestParam String telefone) {
        return buscarMoradorUseCase.buscarMoradorPorTelefone(telefone)
                .map(morador -> ResponseEntity.ok(moradorMapper.toMoradorGetRespBody(morador)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Void> criarMorador(@RequestBody MoradorPostReqBody moradorDTO) {
        var morador = cadastrarMoradorUseCase.cadastrarMorador(moradorMapper.toMorador(moradorDTO));
        return ResponseEntity.created(criarUri(morador.getTelefone())).build();
    }

    @PatchMapping("/{telefoneCadastrado}")
    public ResponseEntity<MoradorPatchRespBody> atualizarMorador(
            @PathVariable String telefoneCadastrado,
            @RequestBody MoradorPostReqBody moradorDTO) {
        var moradorAtualizado = alterarMoradorUseCase.alterarMorador(
                telefoneCadastrado, moradorMapper.toMorador(moradorDTO));
        return ResponseEntity.ok(moradorMapper.toMoradorPatchRespBody(moradorAtualizado));
    }

    private URI criarUri(String telefone) {
        return URI.create("/api/funcionario/" + telefone);
    }
}