// Controlador REST que expone los endpoints de alumnos y titores
package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Alumno;
import org.example.model.Titor;
import org.example.repository.AlumnoRepository;
import org.example.repository.TitorRepository;
import org.example.service.AlumnoService;
import org.example.service.TitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/base")
@CrossOrigin(origins = "*")
public class RestExample {

    public static final String MAPPING = "/base"; // Prefijo de la API

    // Repositorios y servicios inyectados automáticamente por Spring
    @Autowired
    private TitorRepository titorRepository;
    @Autowired
    private TitorService titorService;

    @Autowired
    private AlumnoRepository alumnoRepository;
    @Autowired
    private AlumnoService alumnoService;

    // Endpoint de prueba que devuelve un saludo
    @Operation(summary = "Método que saúda")
    @PostMapping("/saudo")
    public String saudo() {
        return "Boas";
    }

    // Crear un nuevo tutor
    @Operation(summary = "Crear un novo titor")
    @PostMapping("/titor")
    public Titor crearTitor(@RequestBody Titor titor) {
        return titorService.crearOuActualizarTitor(titor);
    }

    // Obtener todos los tutores
    @Operation(summary = "Obter todos os titores")
    @GetMapping("/titores")
    public List<Titor> obterTitores() {
        return titorService.obterTodosOsTitores();
    }

    // Obtener un tutor por su ID
    @Operation(summary = "Obter titor por ID")
    @GetMapping("/titor/{id}")
    public ResponseEntity<Titor> obterTitorPorId(@PathVariable Long id) {
        Optional<Titor> titor = titorService.obterTitorPorId(id);
        return titor.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404 si no existe
    }

    // Actualizar un tutor existente
    @Operation(summary = "Actualizar un titor")
    @PutMapping("/titor/{id}")
    public ResponseEntity<Titor> actualizarTitor(@PathVariable Long id, @RequestBody Titor titorDetails) {
        Optional<Titor> titorOptional = titorService.obterTitorPorId(id);
        if (titorOptional.isPresent()) {
            Titor titor = titorOptional.get();
            titor.setNome(titorDetails.getNome());
            titor.setApelidos(titorDetails.getApelidos());
            Titor titorActualizado = titorService.crearOuActualizarTitor(titor);
            return ResponseEntity.ok(titorActualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar un tutor por ID
    @Operation(summary = "Eliminar un titor")
    @DeleteMapping("/titor/{id}")
    public ResponseEntity<Void> eliminarTitor(@PathVariable Long id) {
        if (titorRepository.existsById(id)) { // Verifica que existe
            titorRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

    // Crear un nuevo alumno
    @Operation(summary = "Crear un novo alumno")
    @PostMapping("/alumno")
    public Alumno crearAlumno(@RequestBody Alumno alumno) {
        return alumnoService.crearOuActualizarAlumno(alumno);
    }

    // Obtener todos los alumnos
    @Operation(summary = "Obter todos os alumnos")
    @GetMapping("/alumnos")
    public List<Alumno> obterAlumnos() {
        return alumnoService.obterTodosOsAlumnos();
    }

    // Obtener un alumno por ID
    @Operation(summary = "Obter alumno por ID")
    @GetMapping("/alumno/{id}")
    public ResponseEntity<Alumno> obterAlumnoPorId(@PathVariable Long id) {
        Optional<Alumno> alumno = alumnoService.obterAlumnoPorId(id);
        return alumno.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar un alumno existente
    @Operation(summary = "Actualizar un alumno")
    @PutMapping("/alumno/{id}")
    public ResponseEntity<Alumno> actualizarAlumno(@PathVariable Long id, @RequestBody Alumno alumnoDetails) {
        Optional<Alumno> alumnoOptional = alumnoService.obterAlumnoPorId(id);
        if (alumnoOptional.isPresent()) {
            Alumno alumno = alumnoOptional.get();
            alumno.setNome(alumnoDetails.getNome());
            alumno.setApelidos(alumnoDetails.getApelidos());
            Alumno alumnoActualizado = alumnoService.crearOuActualizarAlumno(alumno);
            return ResponseEntity.ok(alumnoActualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar un alumno por ID
    @Operation(summary = "Eliminar un alumno")
    @DeleteMapping("/alumno/{id}")
    public ResponseEntity<Void> eliminarAlumno(@PathVariable Long id) {
        if (alumnoRepository.existsById(id)) { // Verifica que existe
            alumnoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
