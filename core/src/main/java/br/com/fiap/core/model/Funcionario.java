package br.com.fiap.core.model;

import br.com.fiap.core.exception.CargoInvalidoException;
import br.com.fiap.core.exception.LoginInvalidoException;
import br.com.fiap.core.exception.SenhaInvalidaException;
import br.com.fiap.core.model.enums.Cargo;

import java.util.Objects;

public class Funcionario {

    private String nome;
    private String login;
    private String senha;
    private Cargo cargo;

    public Funcionario(String nome, String login, String senha, Cargo cargo) {
        this.nome = validarNome(nome);
        this.login = validarLogin(login);
        this.senha = validarSenha(senha);
        this.cargo = validarCargo(cargo);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = validarNome(nome);
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = validarLogin(login);
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = validarSenha(senha);
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = validarCargo(cargo);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return Objects.equals(login, that.login);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(login);
    }

    public static String validarLogin(String login) {
        if (login == null || login.isBlank()) {
            throw new LoginInvalidoException("Login não pode ser nulo ou vazio");
        }
        return login;
    }

    public static String validarSenha(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new SenhaInvalidaException("Senha não pode ser nulo ou vazio");
        }
        if (senha.length() < 6) {
            throw new SenhaInvalidaException("Senha deve ter no mínimo 6 caracteres");
        }
        return senha;
    }

    public static String validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
        return nome;
    }

    public static Cargo validarCargo(Cargo cargo) {
        if (cargo == null) {
            throw new CargoInvalidoException("Cargo não pode ser nulo");
        }
        return cargo;
    }
}
