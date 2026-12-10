package com.mpaz.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mpaz.backend.model.InformePedagogico;

public interface InformeRepository extends JpaRepository<InformePedagogico, String> {
}
