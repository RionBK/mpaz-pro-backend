package com.mpaz.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mpaz.backend.model.Unidad;

public interface UnidadRepository extends JpaRepository<Unidad, String> {
    List<Unidad> findByEstado(String estado);
    List<Unidad> findByCurso(String curso);
}