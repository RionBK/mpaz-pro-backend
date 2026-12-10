package com.mpaz.backend.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mpaz.backend.model.InformePedagogico;
import com.mpaz.backend.model.PerfilUsuario;
import com.mpaz.backend.model.Usuario;
import com.mpaz.backend.repository.InformeRepository;
import com.mpaz.backend.repository.UsuarioRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final InformeRepository informeRepository;

    public AuthController(UsuarioRepository usuarioRepository, InformeRepository informeRepository) {
        this.usuarioRepository = usuarioRepository;
        this.informeRepository = informeRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String email = credenciales.get("email");
        String password = credenciales.get("password");

        return usuarioRepository.findById(email)
                .map(user -> {
                    if (user.getPassword().equals(password)) {
                        return ResponseEntity.ok((Object) user);
                    } else {
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Contraseña incorrecta");
                    }
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario no encontrado"));
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody Usuario nuevoUsuario) {
        if (usuarioRepository.existsById(nuevoUsuario.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El correo ya está registrado");
        }

        Usuario guardado = usuarioRepository.save(nuevoUsuario);

        // Si se registra un estudiante, inicializamos su informe pedagógico en PostgreSQL
        if (guardado.getPerfil() == PerfilUsuario.ESTUDIANTE) {
            informeRepository.save(new InformePedagogico(
                    guardado.getEmail(),
                    guardado.getNombreCompleto(),
                    guardado.getCurso()
            ));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }
}
