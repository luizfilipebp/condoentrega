package br.com.fiap.core.model;

import br.com.fiap.core.exception.ApartamentoInvalidoException;
import br.com.fiap.core.exception.TelefoneInvalidoException;

import java.util.Objects;

public class Morador {
    private String telefone;
    private String numeroApartamento;
    private String nome;
    private String senha;

    public Morador(String telefone, String numeroApartamento, String nome, String senha) {
        this.telefone = validarTelefone(telefone);
        this.numeroApartamento = validarApartamento(numeroApartamento);
        this.nome = nome;
        this.senha = senha;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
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
        return Objects.equals(telefone, morador.telefone);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(telefone);
    }


    public static String validarTelefone(String telefone) {
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new TelefoneInvalidoException("O telefone não pode ser nulo ou vazio.");
        }
        if (!telefone.matches("\\d{10,11}")) { // Exemplo de validação simples para 10 ou 11 dígitos
            throw new TelefoneInvalidoException("O telefone deve conter apenas números e ter 10 ou 11 dígitos.");
        }

        return telefone;
    }

    public static String validarApartamento(String numeroApartamento) {
        if (numeroApartamento == null || numeroApartamento.isBlank()) {
            throw new ApartamentoInvalidoException("Número do apartamento inválido");
        }

        return numeroApartamento;
    }
}
