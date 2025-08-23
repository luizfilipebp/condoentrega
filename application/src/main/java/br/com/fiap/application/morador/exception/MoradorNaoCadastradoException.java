package br.com.fiap.application.morador.exception;

public class MoradorNaoCadastradoException extends RuntimeException {
    public MoradorNaoCadastradoException(String message) {
        super(message);
    }
}
