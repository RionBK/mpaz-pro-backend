package com.mpaz.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "actividades")
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(length = 1000)
    private String descripcion;

    private String asignatura;
    private String curso; // "1.° Básico A" o "1.° Básico B"

    private String unidadId;
    private String unidadTitulo;

    private String nombreArchivo;
    private String rutaArchivo;

    // Estados: PENDIENTE, PUBLICADA, RECHAZADA
    @Column(nullable = false)
    private String estado = "PENDIENTE";

    private String observacionJefatura;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getUnidadId() { return unidadId; }
    public void setUnidadId(String unidadId) { this.unidadId = unidadId; }

    public String getUnidadTitulo() { return unidadTitulo; }
    public void setUnidadTitulo(String unidadTitulo) { this.unidadTitulo = unidadTitulo; }

    public String getNombreArchivo() { return nombreArchivo; }
    public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

    public String getRutaArchivo() { return rutaArchivo; }
    public void setRutaArchivo(String rutaArchivo) { this.rutaArchivo = rutaArchivo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getObservacionJefatura() { return observacionJefatura; }
    public void setObservacionJefatura(String observacionJefatura) { this.observacionJefatura = observacionJefatura; }
}