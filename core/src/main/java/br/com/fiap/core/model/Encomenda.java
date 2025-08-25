package br.com.fiap.core.model;

import java.util.Objects;

public class Encomenda {

    private String codRastreio;
    private String destinatario;
    private String numeroApartamento;
    private String descricao;


    public Encomenda(String codRastreio, String destinatario, String numeroApartamento, String descricao) {
        this.codRastreio = validarCodRastreio(codRastreio);
        this.destinatario = validarDestinatario(destinatario);
        this.numeroApartamento = validarApartamento(numeroApartamento);
        this.descricao = descricao;
    }

    public String getCodRastreio() {
        return codRastreio;
    }

    public void setCodRastreio(String codRastreio) {
        this.codRastreio = codRastreio;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getNumeroApartamento() {
        return numeroApartamento;
    }

    public void setNumeroApartamento(String numeroApartamento) {
        this.numeroApartamento = numeroApartamento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Encomenda encomenda = (Encomenda) o;
        return Objects.equals(codRastreio, encomenda.codRastreio);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codRastreio);
    }

    public static String validarCodRastreio(String codRastreio) {
        if (codRastreio == null || codRastreio.isBlank()) {
            throw new IllegalArgumentException("Código de rastreio inválido");
        }


        return codRastreio;
    }

    public static String validarDestinatario(String destinatario) {
        if (destinatario == null || destinatario.isBlank()) {
            throw new IllegalArgumentException("Destinatário inválido");
        }

        return destinatario;
    }

    public static String validarApartamento(String numeroApartamento) {
        if (numeroApartamento == null || numeroApartamento.isBlank()) {
            throw new IllegalArgumentException("Número do apartamento inválido");
        }

        return numeroApartamento;
    }
}
