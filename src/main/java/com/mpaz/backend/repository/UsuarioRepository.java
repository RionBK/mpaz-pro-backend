package com.mpaz.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mpaz.backend.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {
}
