package br.com.fiap.core.model;

import br.com.fiap.core.exception.ApartamentoInvalidoException;
import br.com.fiap.core.exception.EmailInvalidoException;

import java.util.Objects;

public class Morador {
    private String email;
    private String numeroApartamento;
    private String nome;
    private String senha;

    public Morador(String email, String numeroApartamento, String nome, String senha) {
        this.email = validarEmail(email);
        this.numeroApartamento = validarApartamento(numeroApartamento);
        this.nome = nome;
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumeroApartamento() {
        return numeroApartamento;
    }

    public void setNumeroApartamento(String numeroApartamento) {
        this.numeroApartamento = validarApartamento(numeroApartamento);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Morador morador = (Morador) o;
        return Objects.equals(email, morador.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }


    public static String validarEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new EmailInvalidoException("O email não pode ser nulo ou vazio.");
        }
        if (!email.matches("\\d{10,11}")) { // Exemplo de validação simples para 10 ou 11 dígitos
            throw new EmailInvalidoException("O email deve conter apenas números e ter 10 ou 11 dígitos.");
        }

        return email;
    }

    public static String validarApartamento(String numeroApartamento) {
        if (numeroApartamento == null || numeroApartamento.isBlank()) {
            throw new ApartamentoInvalidoException("Número do apartamento inválido");
        }

        return numeroApartamento;
    }
}
