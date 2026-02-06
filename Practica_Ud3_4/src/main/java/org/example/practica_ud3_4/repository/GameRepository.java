package org.example.practica_ud3_4.repository;

import org.example.practica_ud3_4.model.GameModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio para gestionar operaciones CRUD sobre la entidad GameModel.
 * Incluye un metodo para obtener juegos asociados a un usuario.
 */
public interface GameRepository extends JpaRepository<GameModel, Long> {
    List<GameModel> findByUsuarioId(Long usuarioId);
}
