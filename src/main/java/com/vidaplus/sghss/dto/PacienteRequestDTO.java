package com.vidaplus.sghss.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import java.time.LocalDate;

public class PacienteRequestDTO {

    @NotNull
    private Long usuarioId;

    @NotNull
    @Past
    private LocalDate dataNascimento;

    private String tipoSanguineo;
    private String alergias;
    private String medicamentos;
    private String historicoMedico;
    private String contatoEmergencia;
    private String telefoneEmergencia;
    private String convenioMedico;
    private String numeroConvenio;
    private String observacoes;
    
    // Getters and Setters
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    
    public String getTipoSanguineo() { return tipoSanguineo; }
    public void setTipoSanguineo(String tipoSanguineo) { this.tipoSanguineo = tipoSanguineo; }
    
    public String getAlergias() { return alergias; }
    public void setAlergias(String alergias) { this.alergias = alergias; }
    
    public String getMedicamentos() { return medicamentos; }
    public void setMedicamentos(String medicamentos) { this.medicamentos = medicamentos; }
    
    public String getHistoricoMedico() { return historicoMedico; }
    public void setHistoricoMedico(String historicoMedico) { this.historicoMedico = historicoMedico; }
    
    public String getContatoEmergencia() { return contatoEmergencia; }
    public void setContatoEmergencia(String contatoEmergencia) { this.contatoEmergencia = contatoEmergencia; }
    
    public String getTelefoneEmergencia() { return telefoneEmergencia; }
    public void setTelefoneEmergencia(String telefoneEmergencia) { this.telefoneEmergencia = telefoneEmergencia; }
    
    public String getConvenioMedico() { return convenioMedico; }
    public void setConvenioMedico(String convenioMedico) { this.convenioMedico = convenioMedico; }
    
    public String getNumeroConvenio() { return numeroConvenio; }
    public void setNumeroConvenio(String numeroConvenio) { this.numeroConvenio = numeroConvenio; }
    
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}