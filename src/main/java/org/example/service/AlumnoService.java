// Servicio para manejar la lógica de Alumno
package org.example.service;

import jakarta.transaction.Transactional;
import org.example.model.Alumno;
import org.example.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Marca esta clase como servicio de Spring
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;

    // Constructor con inyección de dependencia
    @Autowired
    public AlumnoService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    @Transactional // Operación transaccional
    public Alumno crearOuActualizarAlumno(Alumno alumno) {
        return alumnoRepository.save(alumno); // Guardar o actualizar
    }

    public List<Alumno> obterTodosOsAlumnos() {
        return alumnoRepository.findAll(); // Obtener todos
    }

    public Optional<Alumno> obterAlumnoPorId(Long id) {
        return alumnoRepository.findById(id); // Buscar por ID
    }
}


