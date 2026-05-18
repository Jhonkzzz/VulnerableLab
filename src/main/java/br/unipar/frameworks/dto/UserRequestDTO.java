package com.exemplo.vulnerablelab.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {

    @NotBlank(message = "O nome não pode estar em branco")
    private String nome;

    @Email(message = "O formato do e-mail é inválido")
    @NotBlank(message = "O e-mail é obrigatório")
    private String email;

    @Size(min = 6, message = "A senha deve conter no mínimo 6 caracteres")
    @NotBlank(message = "A senha é obrigatória")
    private String senha;

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}