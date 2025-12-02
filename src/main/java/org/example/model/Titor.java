// Modelo Titor
package org.example.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "titor") // Nombre de la tabla en la BD
public class Titor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id_titor;

    private String nome;
    private String apelidos;

    // Constructor vacío
    public Titor() {}

    // Constructor con parámetros
    public Titor(String nome, String apelidos) {
        this.nome = nome;
        this.apelidos = apelidos;
    }

    // Getters y Setters
    public Long getId_titor() {
        return id_titor;
    }

    public void setId_titor(Long id_titor) {
        this.id_titor = id_titor;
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
}

