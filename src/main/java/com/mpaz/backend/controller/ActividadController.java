package com.mpaz.backend.controller;

import java.util.List;
import java.util.Optional;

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

import com.mpaz.backend.model.Actividad;
import com.mpaz.backend.model.Unidad;
import com.mpaz.backend.repository.ActividadRepository;
import com.mpaz.backend.repository.UnidadRepository;

@RestController
@RequestMapping("/api/actividades")
@CrossOrigin(origins = "*")
public class ActividadController {

    private static final List<String> CURSOS_EXCLUSIVOS = List.of("1.° Básico A", "1.° Básico B");
    private static final List<String> ESTADOS_UNIDAD_APROBADA = List.of("AUTORIZADO", "PUBLICADO");

    private final ActividadRepository repository;
    private final UnidadRepository unidadRepository;

    public ActividadController(ActividadRepository repository, UnidadRepository unidadRepository) {
        this.repository = repository;
        this.unidadRepository = unidadRepository;
    }

    @PostMapping
    public ResponseEntity<?> subirActividad(@RequestBody Actividad actividad) {
        if (actividad.getCurso() == null) {
            return ResponseEntity.badRequest().body("El curso es obligatorio.");
        }

        String cursoNormalizado = actividad.getCurso().trim()
                .replace("1° Básico A", "1.° Básico A")
                .replace("1° Básico B", "1.° Básico B");

        if (!CURSOS_EXCLUSIVOS.contains(cursoNormalizado)) {
            return ResponseEntity.badRequest().body("Curso permitido: 1.° Básico A o 1.° Básico B.");
        }

        // Validación en servidor: la actividad debe pertenecer a una unidad aprobada por Jefatura UTP
        if (actividad.getUnidadId() == null || actividad.getUnidadId().isBlank()) {
            return ResponseEntity.badRequest().body("Debes asociar la actividad a una unidad aprobada por UTP.");
        }

        Optional<Unidad> unidadOpt = unidadRepository.findById(actividad.getUnidadId());
        if (unidadOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("La unidad seleccionada no existe en el servidor.");
        }

        Unidad unidad = unidadOpt.get();
        if (!ESTADOS_UNIDAD_APROBADA.contains(unidad.getEstado())) {
            return ResponseEntity.badRequest().body("La unidad aún no ha sido aprobada por Jefatura UTP.");
        }

        actividad.setId(null);
        actividad.setCurso(cursoNormalizado);
        actividad.setAsignatura(unidad.getAsignatura());
        actividad.setUnidadTitulo(unidad.getTitulo());
        actividad.setEstado("PENDIENTE");
        actividad.setObservacionJefatura("");

        return ResponseEntity.ok(repository.save(actividad));
    }

    @GetMapping
    public List<Actividad> listarTodas() {
        return repository.findAll().stream()
                .filter(a -> a.getCurso() != null && CURSOS_EXCLUSIVOS.contains(a.getCurso()))
                .toList();
    }

    @GetMapping("/pendientes")
    public List<Actividad> listarPendientes() {
        return repository.findByEstado("PENDIENTE").stream()
                .filter(a -> a.getCurso() != null && CURSOS_EXCLUSIVOS.contains(a.getCurso()))
                .toList();
    }

    @GetMapping("/publicadas")
    public List<Actividad> listarPublicadas() {
        return repository.findByEstado("PUBLICADA").stream()
                .filter(a -> a.getCurso() != null && CURSOS_EXCLUSIVOS.contains(a.getCurso()))
                .toList();
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Actividad> actualizarEstadoActividad(
            @PathVariable Long id,
            @RequestParam("estado") String estado,
            @RequestParam(value = "observacion", defaultValue = "") String observacion
    ) {
        return repository.findById(id).map(actividad -> {
            actividad.setEstado(estado);
            actividad.setObservacionJefatura(observacion);
            return ResponseEntity.ok(repository.save(actividad));
        }).orElse(ResponseEntity.notFound().build());
    }
}