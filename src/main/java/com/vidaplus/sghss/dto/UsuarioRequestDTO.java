package com.vidaplus.sghss.dto;

import com.vidaplus.sghss.domain.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class UsuarioRequestDTO {

    @NotBlank
    private String nome;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String senha;

    @Pattern(regexp = "\\d{11}")
    private String cpf;

    private String telefone;
    private String endereco;

    @NotNull
    private Usuario.TipoUsuario tipo;
    
    // Getters and Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    
    public Usuario.TipoUsuario getTipo() { return tipo; }
    public void setTipo(Usuario.TipoUsuario tipo) { this.tipo = tipo; }
    
    public Usuario toEntity() {
        Usuario usuario = new Usuario();
        usuario.setNome(this.nome);
        usuario.setEmail(this.email);
        usuario.setSenha(this.senha);
        usuario.setCpf(this.cpf);
        usuario.setTelefone(this.telefone);
        usuario.setEndereco(this.endereco);
        usuario.setTipo(this.tipo);
        return usuario;
    }
}