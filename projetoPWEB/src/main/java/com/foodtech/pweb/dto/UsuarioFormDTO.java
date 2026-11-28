package com.foodtech.pweb.dto;

import com.foodtech.pweb.entity.PerfilUsuario;
import jakarta.validation.constraints.*;

/**
 * DTO utilizado para criação e edição administrativa de usuários com Bean Validation.
 */
public class UsuarioFormDTO {

    private Long id;

    @NotBlank(message = "O nome completo é obrigatório.")
    @Size(min = 3, max = 120, message = "O nome completo deve ter entre 3 e 120 caracteres.")
    private String nomeCompleto;

    @NotBlank(message = "O nome de usuário (login) é obrigatório.")
    @Size(min = 3, max = 50, message = "O nome de usuário deve ter entre 3 e 50 caracteres.")
    @Pattern(regexp = "^[a-zA-Z0-9._-]+$", message = "O login deve conter apenas letras, números, ponto, hífen ou sublinhado.")
    private String username;

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "Informe um endereço de e-mail válido.")
    @Size(max = 150, message = "O e-mail deve ter no máximo 150 caracteres.")
    private String email;

    @Size(max = 100, message = "A senha deve ter no máximo 100 caracteres.")
    private String senha;

    @NotNull(message = "Selecione o perfil de acesso do usuário.")
    private PerfilUsuario perfil = PerfilUsuario.USER;

    private Boolean ativo = true;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
