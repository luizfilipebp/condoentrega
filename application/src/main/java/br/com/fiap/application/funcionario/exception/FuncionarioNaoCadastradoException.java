package br.com.fiap.application.funcionario.exception;

public class FuncionarioNaoCadastradoException extends RuntimeException {
    public FuncionarioNaoCadastradoException(String message) {
        super(message);
    }
}
