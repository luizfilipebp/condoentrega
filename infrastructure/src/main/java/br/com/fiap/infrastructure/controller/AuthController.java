package br.com.fiap.infrastructure.controller;

import br.com.fiap.infrastructure.security.TokenService;
import br.com.fiap.infrastructure.security.TokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final TokenService tokenService;

    public AuthController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String username) {
        String token = tokenService.generateToken(username);
        return ResponseEntity.ok(token);
    }
}