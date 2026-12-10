package com.mpaz.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mpaz.backend.model.InformePedagogico;
import com.mpaz.backend.repository.InformeRepository;

@RestController
@RequestMapping("/api/informes")
@CrossOrigin(origins = "*")
public class InformeController {

    private final InformeRepository informeRepository;

    public InformeController(InformeRepository informeRepository) {
        this.informeRepository = informeRepository;
    }

    @GetMapping("/{email}")
    public ResponseEntity<InformePedagogico> obtenerPorEstudiante(@PathVariable String email) {
        return informeRepository.findById(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{email}/validar")
    public ResponseEntity<InformePedagogico> validarInforme(
            @PathVariable String email,
            @RequestBody InformePedagogico datosActualizados) {

        return informeRepository.findById(email)
                .map(informe -> {
                    informe.setObservacionDocente(datosActualizados.getObservacionDocente());
                    informe.setValidado(true);
                    return ResponseEntity.ok(informeRepository.save(informe));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
