package com.mpaz.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "unidades")
public class Unidad {

    @Id
    private String id;

    private String titulo;
    private String asignatura;
    private String curso; // "1.° Básico A" o "1.° Básico B"
    private String responsable;

    // Estados: EN_REVISION, AUTORIZADO, RECHAZADO, PUBLICADO, DESHABILITADO
    @Column(nullable = false)
    private String estado = "EN_REVISION";

    private String ultimaActualizacion;

    @Column(length = 1000)
    private String explicacionEscrita;

    @Column(length = 1000)
    private String observacionesUTP;

    public Unidad() {
    }

    public Unidad(
            String id,
            String titulo,
            String asignatura,
            String curso,
            String responsable,
            String estado,
            String ultimaActualizacion,
            String explicacionEscrita,
            String observacionesUTP
    ) {
        this.id = id;
        this.titulo = titulo;
        this.asignatura = asignatura;
        this.curso = curso;
        this.responsable = responsable;
        this.estado = estado;
        this.ultimaActualizacion = ultimaActualizacion;
        this.explicacionEscrita = explicacionEscrita;
        this.observacionesUTP = observacionesUTP;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(String ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }

    public String getExplicacionEscrita() { return explicacionEscrita; }
    public void setExplicacionEscrita(String explicacionEscrita) { this.explicacionEscrita = explicacionEscrita; }

    public String getObservacionesUTP() { return observacionesUTP; }
    public void setObservacionesUTP(String observacionesUTP) { this.observacionesUTP = observacionesUTP; }
}