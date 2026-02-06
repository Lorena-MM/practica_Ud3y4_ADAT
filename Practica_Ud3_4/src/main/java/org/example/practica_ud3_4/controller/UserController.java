package org.example.practica_ud3_4.controller;

import org.example.practica_ud3_4.model.UserModel;
import org.example.practica_ud3_4.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST encargado de gestionar las peticiones relacionadas con los usuarios.
 */
@RestController
@RequestMapping("/usuarios")

public class UserController{

    /**
     * Servicio de usuarios.
     */
    private final UserService userService;

    /**
     * Constructor que inyecta el servicio de usuarios.
     *
     * @param userService servicio de usuarios.
     */
    public UserController(UserService userService){

        this.userService = userService;
    }

    /**
     * Obtiene la lista de todos los usuarios.
     *
     * @return lista de usuarios
     */
    @GetMapping
    public List<UserModel> getUsers(){
        return userService.getListUsers();
    }

    /**
     * Crea un nuevo usuario.
     *
     * @param user objeto UserModel recibido en el cuerpo de la petición
     * @return usuario creado
     */
    @PostMapping
    public UserModel createUser (@RequestBody UserModel user){

        return userService.createUser(user);
    }
}
