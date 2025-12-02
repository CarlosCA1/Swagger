// Repositorio JPA para Alumno
package org.example.repository;

import org.example.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    // Hereda métodos CRUD básicos de JpaRepository
}
