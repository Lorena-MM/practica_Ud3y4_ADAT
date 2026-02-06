package org.example.practica_ud3_4.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


/**
 * Usuario que esta en el sistema.
 */

@Data
@Entity
@Table(name= "usuarios")
public class UserModel {
    /**
     * Identificador único del usuario.
     */
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre y correo del usuario.
     */
    private  String nombre;
    @Column(name = "email")
    private  String mail;

    /**
     * Lista de juegos asociados al usuario.
     * Relación uno a muchos con GameModel.
     */
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<GameModel> juegos = new ArrayList<>();
}