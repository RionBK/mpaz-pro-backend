package com.mpaz.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mpaz.backend.model.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    List<Actividad> findByEstado(String estado);
    List<Actividad> findByCursoAndEstado(String curso, String estado);
}