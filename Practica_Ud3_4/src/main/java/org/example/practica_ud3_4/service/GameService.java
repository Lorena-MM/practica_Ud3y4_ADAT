package org.example.practica_ud3_4.service;

import org.example.practica_ud3_4.model.GameModel;
import org.example.practica_ud3_4.model.UserModel;
import org.example.practica_ud3_4.repository.GameRepository;
import org.example.practica_ud3_4.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
/**
 * Servicio encargado de gestionar las operaciones relacionadas con los juegos.
 * Permite crear, actualizar, eliminar y consultar juegos asociados a un usuario.
 */
@Service
public class GameService {
    /**
     * Repositorio para acceder a los datos de los juegos y de los usuarios.
     */
    private final GameRepository gameRepository;
    private final UserRepository userRepository;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param gameRepository repositorio de juegos
     * @param userRepository repositorio de usuarios
     */
    public GameService (GameRepository gameRepository, UserRepository userRepository){
        this.gameRepository = gameRepository;
        this.userRepository = userRepository;
    }

    /**
     * Obtiene la lista de juegos de un usuario concreto.
     *
     * @param userId identificador del usuario
     * @return lista de juegos del usuario
     */
    public List<GameModel> getGameByUser(Long userId){
        return gameRepository.findByUsuarioId(userId);
    }

    /**
     * Obtiene los juegos asociados a un usuario.
     *
     * @param userId identificador del usuario
     * @return lista de juegos
     */
    public List<GameModel> gamesUser(Long userId){
        return gameRepository.findByUsuarioId(userId);
    }

    /**
     * Crea un nuevo juego y lo asocia a un usuario existente.
     *
     * @param userId identificador del usuario
     * @param game objeto GameModel a crear
     * @return juego guardado
     */
    public GameModel createGame (Long userId, GameModel game) {
        UserModel user = userRepository.findById(userId).orElseThrow(() ->
            new RuntimeException("Usuario no encontrado"));
        game.setUsuario(user);
        user.getJuegos().add(game);
        return gameRepository.save(game);
    }

    /**
     * Elimina un juego por su identificador.
     *
     * @param id identificador del juego
     */
    public void deleteGame(Long id) {
        gameRepository.deleteById(id);
    }
    /**
     * Actualiza los datos de un juego existente por su id.
     *
     * @param gameId identificador del juego
     * @param updateGame objeto con los nuevos datos
     * @return juego actualizado
     */
    public GameModel updateGame (Long gameId, GameModel updateGame){
        GameModel existGame = gameRepository.findById(gameId).orElseThrow(() ->
                new RuntimeException("Juego no encontrado"));
        existGame.setTitulo(updateGame.getTitulo());
        existGame.setPlataforma(updateGame.getPlataforma());
        existGame.setGenero(updateGame.getGenero());
        existGame.setYear(updateGame.getYear());

        return gameRepository.save(existGame);
    }
}
