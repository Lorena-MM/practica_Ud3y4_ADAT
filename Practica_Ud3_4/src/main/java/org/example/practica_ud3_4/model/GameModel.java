package org.example.practica_ud3_4.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

/**
 * Juego dentro del sistema.
 * Cada juego pertenece a un usuario.
 */
@Data
@Entity
@Table(name = "juegos")
public class GameModel {
    /**
     * Identificador único del juego.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Título, plataforma, genero y año del juego.
     */
    @Column(nullable = false)
    private String titulo;
    private String plataforma;
    private String genero;
    private int year;

    /**
     * Usuario al que pertenece el videojuego.
     * Relación muchos a uno con UserModel.
     */
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private UserModel usuario;

}
