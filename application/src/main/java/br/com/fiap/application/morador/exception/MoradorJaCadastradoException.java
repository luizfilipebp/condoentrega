package br.com.fiap.application.morador.exception;

public class MoradorJaCadastradoException extends RuntimeException {
    public MoradorJaCadastradoException(String message) {
        super(message);
    }
}
