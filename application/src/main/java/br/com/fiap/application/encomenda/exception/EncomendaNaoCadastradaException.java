package br.com.fiap.application.encomenda.exception;

public class EncomendaNaoCadastradaException extends RuntimeException {
    public EncomendaNaoCadastradaException(String message) {
        super(message);
    }
}
