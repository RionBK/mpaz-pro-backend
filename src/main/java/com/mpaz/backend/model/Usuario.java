package com.mpaz.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    private String email;
    private String password;
    private String nombreCompleto;

    @Enumerated(EnumType.STRING)
    private PerfilUsuario perfil;

    private String curso = "1.° Básico";

    public Usuario() {}

    public Usuario(String email, String password, String nombreCompleto, PerfilUsuario perfil, String curso) {
        this.email = email;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.perfil = perfil;
        this.curso = curso;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public PerfilUsuario getPerfil() { return perfil; }
    public void setPerfil(PerfilUsuario perfil) { this.perfil = perfil; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
}
