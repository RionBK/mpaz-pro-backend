package com.mpaz.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mpaz.backend.model.EstadoUnidad;
import com.mpaz.backend.model.InformePedagogico;
import com.mpaz.backend.model.PerfilUsuario;
import com.mpaz.backend.model.Unidad;
import com.mpaz.backend.model.Usuario;
import com.mpaz.backend.repository.InformeRepository;
import com.mpaz.backend.repository.UnidadRepository;
import com.mpaz.backend.repository.UsuarioRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository userRepo, UnidadRepository unidadRepo, InformeRepository informeRepo) {
        return args -> {
            if (userRepo.count() == 0) {
                userRepo.save(new Usuario("emilia@estudiante.cl", "1234", "Emilia Soto", PerfilUsuario.ESTUDIANTE, "1.° Básico A"));
                userRepo.save(new Usuario("carolina@profesor.cl", "1234", "Carolina Muñoz", PerfilUsuario.DOCENTE, "1.° Básico A"));
                userRepo.save(new Usuario("direccion@jefatura.cl", "1234", "Jefatura UTP", PerfilUsuario.UTP, "1.° Básico A"));
                userRepo.save(new Usuario("admin@admin.cl", "1234", "Administrador Sistema", PerfilUsuario.ADMINISTRADOR, "1.° Básico A"));

                informeRepo.save(new InformePedagogico("emilia@estudiante.cl", "Emilia Soto", "1.° Básico A"));
            }

            if (unidadRepo.count() == 0) {
                unidadRepo.save(new Unidad(
                        "U1_LENG",
                        "Unidad 1 · Comenzando a leer",
                        "Lenguaje y Comunicación",
                        "1.° Básico A",
                        "Carolina Muñoz",
                        EstadoUnidad.AUTORIZADO.name(),
                        "Actualizado Hoy",
                        "Comprensión de lecturas breves y vocales.",
                        "Aprobada por Jefatura UTP"
                ));
                unidadRepo.save(new Unidad(
                        "U2_CCNN",
                        "Unidad 2 · Seres vivos",
                        "Ciencias Naturales",
                        "1.° Básico B",
                        "Paula Díaz",
                        EstadoUnidad.EN_REVISION.name(),
                        "Actualizado Hoy",
                        "Exploración del entorno natural.",
                        ""
                ));
            }
        };
    }
}