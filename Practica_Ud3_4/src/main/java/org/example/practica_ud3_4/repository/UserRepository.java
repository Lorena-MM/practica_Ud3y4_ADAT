package org.example.practica_ud3_4.repository;

import org.example.practica_ud3_4.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para gestionar operaciones CRUD sobre la entidad UserModel.
 * Extiende JpaRepository para proporcionar métodos de acceso a datos.
 */
public interface UserRepository extends JpaRepository <UserModel, Long> {
}
