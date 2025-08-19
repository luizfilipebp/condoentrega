package br.com.fiap.application.exception;

public class MoradorNaoCadastradoException extends RuntimeException {
    public MoradorNaoCadastradoException(String message) {
        super(message);
    }
}
