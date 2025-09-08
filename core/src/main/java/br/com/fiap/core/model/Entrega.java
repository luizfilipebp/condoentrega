package br.com.fiap.core.model;

import java.time.LocalDateTime;

public class Entrega {
    private Long id;
    private String codRastreio;
    private String moradorResponsavel;
    private String porteiroResponsavel;
    private LocalDateTime dataHoraEntrega;

    public Entrega(Long id, String codRastreio, String moradorResponsavel, String porteiroResponsavel, LocalDateTime dataHoraEntrega) {
        this.id = id;
        this.codRastreio = Encomenda.validarCodRastreio(codRastreio);
        this.moradorResponsavel = Morador.validarEmail(moradorResponsavel);
        this.porteiroResponsavel = Funcionario.validarLogin(porteiroResponsavel);
        this.dataHoraEntrega = validarDataHoraEntrega(dataHoraEntrega);
    }

    public Entrega(String codRastreio, String moradorResponsavel, String porteiroResponsavel) {
        this.codRastreio = Encomenda.validarCodRastreio(codRastreio);
        this.moradorResponsavel = Morador.validarEmail(moradorResponsavel);
        this.porteiroResponsavel = Funcionario.validarLogin(porteiroResponsavel);
        this.dataHoraEntrega = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getCodRastreio() {
        return codRastreio;
    }

    public String getMoradorResponsavel() {
        return moradorResponsavel;
    }

    public String getPorteiroResponsavel() {
        return porteiroResponsavel;
    }

    public LocalDateTime getDataHoraEntrega() {
        return dataHoraEntrega;
    }

    // valida DataHoraEntrega
    private static LocalDateTime validarDataHoraEntrega(LocalDateTime dataHoraEntrega) {
        if (dataHoraEntrega == null) {
            throw new IllegalArgumentException("Data e hora da entrega não podem ser nulas");
        }
        if (dataHoraEntrega.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Data e hora da entrega não podem ser no futuro");
        }
        return dataHoraEntrega;
    }
}
