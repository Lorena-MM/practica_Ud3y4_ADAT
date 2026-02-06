package org.example.practica_ud3_4.service;

import org.example.practica_ud3_4.model.UserModel;
import org.example.practica_ud3_4.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio encargado de gestionar las operaciones relacionadas con los usuarios.
 * Proporciona métodos para crear usuarios y obtener la lista completa.
 * Intermediario entre el controlador y el repositorio.
 */
@Service
public class UserService {
    /**
     * Repositorio para acceder a los datos de los usuarios.
     */
    private final UserRepository userRepository;

    /**
     * Constructor del servicio que inyecta el repositorio de usuarios.
     * @return userRepository  devuelve el repositorio de usuarios.
     */
    public UserService (UserRepository userRepository){
        this.userRepository = userRepository;
    }

    /**
     * Crea y guarda un nuevo usuario en la base de datos.
     * @param user objeto UserModel con los datos del usuario.
     * @return el usuario creado.
     */
    public UserModel createUser(UserModel user){
        return userRepository.save(user);
    }

    /**
     * Obtiene la lista completa de usuarios registrados.
     * @return lista de usuarios.
     */
    public List<UserModel> getListUsers (){
        return userRepository.findAll();
    }
}
