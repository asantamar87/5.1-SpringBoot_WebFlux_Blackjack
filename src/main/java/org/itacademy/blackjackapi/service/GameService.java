package org.itacademy.blackjackapi.service;

import lombok.RequiredArgsConstructor;
import org.itacademy.blackjackapi.entity.*;
import org.itacademy.blackjackapi.exception.GameNotFoundException;
import org.itacademy.blackjackapi.repository.mongo.GameRepository;
import org.itacademy.blackjackapi.repository.mysql.PlayerRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;

    /**
     * Crea un mazo de cartas estándar y lo baraja.
     * @return Una lista de cartas barajadas.
     */
    private List<Card> createDeck() {
        List<Card> deck = new ArrayList<>();
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        int[] values = {2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 11};
        for (Suit suit : Suit.values()) {
            for (int i = 0; i < ranks.length; i++) {
                deck.add(new Card(suit, ranks[i], values[i]));
            }
        }
        Collections.shuffle(deck);
        return deck;
    }

    /**
     * Calcula la puntuación de una mano de cartas.
     * Maneja el valor del As como 1 u 11 según convenga.
     *
     * @param hand
     * @return La puntuación total de la mano.
     */
    private int calculateScore(List<Card> hand) {
        int score = hand.stream().mapToInt(Card::getValue).sum();
        long aceCount = hand.stream().filter(c -> "A".equals(c.getRank())).count();
        // Convierte el valor de un As de 11 a 1 si el jugador se pasa de 21
        while (score > 21 && aceCount > 0) {
            score -= 10;
            aceCount--;
        }
        return score;
    }


    // --- Lógica principal del servicio ---

    /**
     * Crea una nueva partida para un jugador dado.
     * Si el jugador no existe, lo crea.
     * Reparte las cartas iniciales y verifica si el jugador tiene Blackjack.
     *
     * @param playerName El nombre del jugador.
     * @return Un Mono con la partida creada.
     */
    public Mono<Game> createGame(String playerName) {
        // Busca el jugador por nombre, si no existe, lo crea
        return playerRepository.findByName(playerName)
                .switchIfEmpty(playerRepository.save(new Player(playerName)))
                .flatMap(player -> {
                    Game newGame = new Game();
                    newGame.setPlayerId(player.getId());
                    List<Card> deck = createDeck();

                    // Reparte las 2 primeras cartas al jugador y al crupier
                    newGame.getPlayerHand().add(deck.remove(0));
                    newGame.getDealerHand().add(deck.remove(0));
                    newGame.getPlayerHand().add(deck.remove(0));
                    newGame.getDealerHand().add(deck.remove(0));

                    newGame.setPlayerScore(calculateScore(newGame.getPlayerHand()));
                    newGame.setDealerScore(calculateScore(newGame.getDealerHand()));
                    newGame.setStatus("IN_PROGRESS");

                    // Si el jugador tiene Blackjack, gana automáticamente
                    if (newGame.getPlayerScore() == 21) {
                        newGame.setStatus("PLAYER_WINS");
                        player.setWins(player.getWins() + 1);
                        // Guarda el jugador actualizado y luego devuelve el juego
                        return playerRepository.save(player).thenReturn(newGame);
                    }

                    return Mono.just(newGame);
                })
                .flatMap(gameRepository::save); // Guarda el nuevo juego en MongoDB
    }


    /** * Busca una partida por su ID.
     * Si no se encuentra, lanza una excepción.
     *
     * @param id El ID de la partida.
     * @return Un Mono con la partida encontrada.
     * @throws GameNotFoundException si no se encuentra la partida.
     */
    public Mono<Game> findGameById(String id) {
        return gameRepository.findById(id)
                .switchIfEmpty(Mono.error(new GameNotFoundException("No s'ha trobat la partida amb id " + id)));
    }
    public Mono<Void> deleteGame(String id) {
        return gameRepository.deleteById(id);
    }

    // El jugador pide una carta
    public Mono<Game> hit(String gameId) {
        return findGameById(gameId)
                .flatMap(game -> {
                    // No se puede jugar si la partida ha terminado
                    if (!"IN_PROGRESS".equals(game.getStatus())) {
                        return Mono.just(game);
                    }

                    List<Card> deck = createDeck(); // Simplificación: usamos un mazo nuevo
                    game.getPlayerHand().add(deck.remove(0));
                    game.setPlayerScore(calculateScore(game.getPlayerHand()));

                    // Si el jugador se pasa de 21, pierde
                    if (game.getPlayerScore() > 21) {
                        game.setStatus("DEALER_WINS");
                    }

                    return gameRepository.save(game);
                });
    }

    // El jugador se planta, turno del crupier

    /**
     * El jugador decide plantarse, y es el turno del crupier.
     * El crupier pide cartas hasta alcanzar una puntuación de 17 o más.
     * Luego se determina el ganador de la partida.
     *
     * @param gameId El ID de la partida.
     * @return Un Mono con la partida actualizada después del turno del crupier.
     */
    public Mono<Game> stand(String gameId) {
        return findGameById(gameId)
                .flatMap(game -> {
                    if (!"IN_PROGRESS".equals(game.getStatus())) {
                        return Mono.just(game);
                    }
                    // El crupier pide cartas hasta llegar a 17 o más
                    while (game.getDealerScore() < 17) {
                        List<Card> deck = createDeck(); // Simplificación
                        game.getDealerHand().add(deck.remove(0));
                        game.setDealerScore(calculateScore(game.getDealerHand()));
                    }

                    return determineWinner(game);
                })
                .flatMap(gameRepository::save);
    }

    /**
     * Determina el ganador de la partida y actualiza el estado del juego.
     * Si el jugador gana, incrementa su número de victorias.
     *
     * @param game
     * @return Un Mono con la partida actualizada con el resultado.
     */
    private Mono<Game> determineWinner(Game game) {
        // Si el crupier se pasa o el jugador tiene más puntos, el jugador gana
        if (game.getDealerScore() > 21 || game.getPlayerScore() > game.getDealerScore()) {
            game.setStatus("PLAYER_WINS");
            // Incrementa las victorias del jugador y lo guarda
            return playerRepository.findById(game.getPlayerId())
                    .flatMap(player -> {
                        player.setWins(player.getWins() + 1);
                        return playerRepository.save(player);
                    })
                    .thenReturn(game); // Devuelve el juego actualizado
        } else if (game.getPlayerScore() < game.getDealerScore()) {
            game.setStatus("DEALER_WINS");
        } else {
            game.setStatus("PUSH"); // Empate
        }
        return Mono.just(game);
    }

    /**
     * Obtiene el ranking de jugadores ordenados por número de victorias.
     *
     * @return Un Flux con los jugadores ordenados por victorias.
     */
    public Flux<Player> getRanking() {
        return playerRepository.findAllByOrderByWinsDesc();
    }


    /**
     * Actualiza el nombre de un jugador dado su ID.
     * Si el jugador no existe, lanza una excepción.
     *
     * @param playerId
     * @param newName
     * @return El jugador actualizado.
     * @throws RuntimeException si el jugador no existe.
     */
    public Mono<Player> updatePlayerName(Long playerId, String newName) {
        return playerRepository.findById(playerId)
                .flatMap(player -> {
                    player.setName(newName);
                    return playerRepository.save(player);
                });
    }
}