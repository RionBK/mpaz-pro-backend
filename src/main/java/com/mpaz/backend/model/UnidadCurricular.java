package com.mpaz.backend.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "unidades_curriculares")
public class UnidadCurricular {

    @Id
    private String id;
    private String titulo;
    private String asignatura;
    private String responsable;

    @Enumerated(EnumType.STRING)
    private EstadoUnidad estado;

    private String ultimaActualizacion;

    @Column(length = 1000)
    private String explicacionEscrita;

    @Column(length = 500)
    private String observacionesUTP;

    @PrePersist
    public void generarId() {
        if (this.id == null || this.id.isBlank()) {
            this.id = UUID.randomUUID().toString();
        }
    }

    public UnidadCurricular() {}

    public UnidadCurricular(String id, String titulo, String asignatura, String responsable, EstadoUnidad estado, String ultimaActualizacion, String explicacionEscrita, String observacionesUTP) {
        this.id = id;
        this.titulo = titulo;
        this.asignatura = asignatura;
        this.responsable = responsable;
        this.estado = estado;
        this.ultimaActualizacion = ultimaActualizacion;
        this.explicacionEscrita = explicacionEscrita;
        this.observacionesUTP = observacionesUTP;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }
    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }
    public EstadoUnidad getEstado() { return estado; }
    public void setEstado(EstadoUnidad estado) { this.estado = estado; }
    public String getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(String ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
    public String getExplicacionEscrita() { return explicacionEscrita; }
    public void setExplicacionEscrita(String explicacionEscrita) { this.explicacionEscrita = explicacionEscrita; }
    public String getObservacionesUTP() { return observacionesUTP; }
    public void setObservacionesUTP(String observacionesUTP) { this.observacionesUTP = observacionesUTP; }
}