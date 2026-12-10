package com.mpaz.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "informes_pedagogicos")
public class InformePedagogico {

    @Id
    private String estudianteEmail;
    private String nombreEstudiante;
    private String curso = "1.° Básico A";
    private String asignatura = "Lenguaje y Comunicación";
    private String unidad = "Unidad 1";
    private String periodo = "Marzo — Abril 2025";

    @Column(length = 500)
    private String fortalezas = "• Reconoce mensajes en textos breves.\n• Identifica sonidos iniciales y vocales.";

    @Column(length = 500)
    private String contenidosDebiles = "• Comprensión de narraciones complejas.\n• Orden temporal de sucesos.";

    @Column(length = 500)
    private String observacionDocente = "Demuestra interés y participa activamente. Se recomienda continuar reforzando la segmentación silábica.";

    private boolean validado = false;

    public InformePedagogico() {}

    public InformePedagogico(String estudianteEmail, String nombreEstudiante, String curso) {
        this.estudianteEmail = estudianteEmail;
        this.nombreEstudiante = nombreEstudiante;
        this.curso = curso;
    }

    public String getEstudianteEmail() { return estudianteEmail; }
    public void setEstudianteEmail(String estudianteEmail) { this.estudianteEmail = estudianteEmail; }
    public String getNombreEstudiante() { return nombreEstudiante; }
    public void setNombreEstudiante(String nombreEstudiante) { this.nombreEstudiante = nombreEstudiante; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }
    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public String getFortalezas() { return fortalezas; }
    public void setFortalezas(String fortalezas) { this.fortalezas = fortalezas; }
    public String getContenidosDebiles() { return contenidosDebiles; }
    public void setContenidosDebiles(String contenidosDebiles) { this.contenidosDebiles = contenidosDebiles; }
    public String getObservacionDocente() { return observacionDocente; }
    public void setObservacionDocente(String observacionDocente) { this.observacionDocente = observacionDocente; }
    public boolean isValidado() { return validado; }
    public void setValidado(boolean validado) { this.validado = validado; }
}