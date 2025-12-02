// Modelo Alumno
package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alumno") // Nombre de la tabla en la base de datos
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_alumno;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "apelidos", nullable = false, length = 150)
    private String apelidos;

    @ManyToOne // Relación Many-to-One con Titor
    @JoinColumn(name = "id_titor", nullable = false) // FK
    private Titor titor;

    // Constructor vacío
    public Alumno() {}

    // Constructor con parámetros
    public Alumno(String nome, String apelidos, Titor titor) {
        this.nome = nome;
        this.apelidos = apelidos;
        this.titor = titor;
    }

    // Getters y Setters
    public Long getId_alumno() {
        return id_alumno;
    }

    public void setId_alumno(Long id_alumno) {
        this.id_alumno = id_alumno;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getApelidos() {
        return apelidos;
    }

    public void setApelidos(String apelidos) {
        this.apelidos = apelidos;
    }

    public Titor getTitor() {
        return titor;
    }

    public void setTitor(Titor titor) {
        this.titor = titor;
    }
}
