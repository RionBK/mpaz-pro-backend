package com.mpaz.backend.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mpaz.backend.model.Unidad;
import com.mpaz.backend.repository.UnidadRepository;

@RestController
@RequestMapping("/api/unidades")
@CrossOrigin(origins = "*")
public class UnidadController {

    private static final List<String> CURSOS_EXCLUSIVOS = List.of("1.° Básico A", "1.° Básico B");

    private final UnidadRepository repository;

    public UnidadController(UnidadRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Unidad> listarTodas() {
        return repository.findAll().stream()
                .filter(u -> u.getCurso() != null && CURSOS_EXCLUSIVOS.contains(u.getCurso()))
                .toList();
    }

    @PostMapping
    public ResponseEntity<?> guardarOActualizarUnidad(@RequestBody Unidad unidad) {
        if (unidad.getCurso() == null) {
            return ResponseEntity.badRequest().body("El curso es obligatorio.");
        }

        String cursoNormalizado = unidad.getCurso().trim()
                .replace("1° Básico A", "1.° Básico A")
                .replace("1° Básico B", "1.° Básico B");

        if (!CURSOS_EXCLUSIVOS.contains(cursoNormalizado)) {
            return ResponseEntity.badRequest().body("Curso permitido: 1.° Básico A o 1.° Básico B.");
        }

        if (unidad.getId() == null || unidad.getId().isBlank()) {
            unidad.setId("UNI_" + UUID.randomUUID().toString().substring(0, 8));
        }

        unidad.setCurso(cursoNormalizado);

        if (unidad.getEstado() == null || unidad.getEstado().isBlank()) {
            unidad.setEstado("EN_REVISION");
        }
        if (unidad.getObservacionesUTP() == null) {
            unidad.setObservacionesUTP("");
        }

        return ResponseEntity.ok(repository.save(unidad));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Unidad> actualizarEstadoUnidad(
            @PathVariable String id,
            @RequestParam("estado") String estado,
            @RequestParam(value = "observacion", defaultValue = "") String observacion
    ) {
        return repository.findById(id).map(unidad -> {
            unidad.setEstado(estado);
            unidad.setObservacionesUTP(observacion);
            return ResponseEntity.ok(repository.save(unidad));
        }).orElse(ResponseEntity.notFound().build());
    }
}