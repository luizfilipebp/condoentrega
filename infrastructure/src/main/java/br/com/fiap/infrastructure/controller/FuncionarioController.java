package br.com.fiap.infrastructure.controller;


import br.com.fiap.infrastructure.dto.funcionario.FuncionarioGetRespBody;
import br.com.fiap.infrastructure.dto.funcionario.FuncionarioPatchReqBody;
import br.com.fiap.infrastructure.dto.funcionario.FuncionarioPatchRespBody;
import br.com.fiap.infrastructure.dto.funcionario.FuncionarioPostReqBody;
import br.com.fiap.infrastructure.mapper.FuncionarioMapper;
import br.com.fiap.usecase.funcionario.AlterarFuncionarioUseCase;
import br.com.fiap.usecase.funcionario.BuscarFuncionarioUseCase;
import br.com.fiap.usecase.funcionario.CadastrarFuncionarioUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/funcionario")
@RequiredArgsConstructor
public class FuncionarioController {

    private final AlterarFuncionarioUseCase alterarFuncionarioUseCase;
    private final CadastrarFuncionarioUseCase cadastrarFuncionarioUseCase;
    private final BuscarFuncionarioUseCase buscarFuncionarioUseCase;
    private final FuncionarioMapper funcionarioMapper;

    @GetMapping
    public ResponseEntity<FuncionarioGetRespBody> buscarFuncionario(@RequestParam String login) {
        return buscarFuncionarioUseCase.buscarFuncionarioPorLogin(login)
                .map(funcionario -> ResponseEntity.ok(funcionarioMapper.toFuncionarioGetRespBody(funcionario)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Void> criarFuncionario(@RequestBody FuncionarioPostReqBody funcionarioDTO) {
        var funcionario = cadastrarFuncionarioUseCase.cadastrarFuncionario(funcionarioMapper.toFuncionario(funcionarioDTO));
        return ResponseEntity.created(criarUri(funcionario.getLogin())).build();
    }

    @PatchMapping("/{login}")
    public ResponseEntity<FuncionarioPatchRespBody> atualizarFuncionario(
            @PathVariable String login,
            @RequestBody FuncionarioPatchReqBody funcionarioDTO) {
        var FuncionarioAtualizado = alterarFuncionarioUseCase.alterarFuncionario(
                login, funcionarioMapper.toFuncionario(funcionarioDTO));
        return ResponseEntity.ok(funcionarioMapper.toFuncionarioPatchRespBody(FuncionarioAtualizado));
    }

    private URI criarUri(String login) {
        return URI.create("/api/funcionario/" + login);
    }
}