package org.itacademy.blackjackapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.itacademy.blackjackapi.dto.GameResponseDTO;
import org.itacademy.blackjackapi.dto.PlayerNameDTO;
import org.itacademy.blackjackapi.mapper.GameMapper;
import org.itacademy.blackjackapi.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;
    private final GameMapper gameMapper;


    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<GameResponseDTO> createGame(@Valid @RequestBody PlayerNameDTO playerNameDTO) {
        return gameService.createGame(playerNameDTO.getName())
                .map(gameMapper::toDto);
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<GameResponseDTO>> getGameDetails(@PathVariable String id) {
        return gameService.findGameById(id)
                .map(gameMapper::toDto)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/hit")
    public Mono<GameResponseDTO> hit(@PathVariable String id) {
        return gameService.hit(id)
                .map(gameMapper::toDto);
    }

    @PostMapping("/{id}/stand")
    public Mono<GameResponseDTO> stand(@PathVariable String id) {
        return gameService.stand(id)
                .map(gameMapper::toDto);
    }

    @DeleteMapping("/{id}/delete")
    public Mono<ResponseEntity<Void>> deleteGame(@PathVariable String id) {
        return gameService.deleteGame(id)
                .then(Mono.just(ResponseEntity.noContent().build()));
    }

}