package org.example.practica_ud3_4.controller;

import org.example.practica_ud3_4.model.GameModel;
import org.example.practica_ud3_4.service.GameService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * Controlador REST encargado de gestionar las peticiones relacionadas con los juegos.
 * Permite listar, crear, actualizar y eliminar juegos asociados a un usuario.
 */
@RestController
@RequestMapping("/juegos")
public class GameController {

    /**
     * Servicio de juegos.
     */
    private final GameService gameService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param gameService servicio de juegos
     */
    public GameController(GameService gameService){
        this.gameService = gameService;
    }

    /**
     * Obtiene los juegos asociados a un usuario.
     *
     * @param id identificador del usuario
     * @return lista de juegos del usuario
     */
    @GetMapping("/usuarios/{id}")
    public List<GameModel> gameByUser(@PathVariable Long id){

        return gameService.getGameByUser(id);
    }

    /**
     * Crea un nuevo juego asociado a un usuario.
     *
     * @param id identificador del usuario
     * @param game objeto GameModel recibido en el cuerpo de la petición
     * @return juego creado
     */
    @PostMapping("/usuarios/{id}")
    public GameModel createGame(@PathVariable Long id, @RequestBody GameModel game){
        return gameService.createGame(id, game);
    }

    /**
     * Elimina un juego por su identificador.
     *
     * @param id identificador del juego
     */
    @DeleteMapping ("/{id}")
    public void deleteGame(@PathVariable Long id){

        gameService.deleteGame(id);
    }

    /**
     * Actualiza los datos de un juego existente. El usuario no puede modificarse.
     *
     * @param id identificador del juego
     * @param game objeto con los nuevos datos del juego
     * @return juego actualizado
     */
    @PutMapping ("/{id}")
    public GameModel updateGame( @PathVariable Long id, @RequestBody GameModel game) {
        return gameService.updateGame(id, game);
    }

}
