package com.vidaplus.sghss.dto;

public class AuthResponseDTO {
    private String token;
    private String tipo;
    private String nome;
    private String email;
    private Long usuarioId;
    
    public AuthResponseDTO() {}
    
    public AuthResponseDTO(String token, String tipo, String nome, String email, Long usuarioId) {
        this.token = token;
        this.tipo = tipo;
        this.nome = nome;
        this.email = email;
        this.usuarioId = usuarioId;
    }
    
    // Getters and Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
}