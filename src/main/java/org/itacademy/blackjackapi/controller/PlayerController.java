package org.itacademy.blackjackapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.itacademy.blackjackapi.dto.PlayerNameDTO;
import org.itacademy.blackjackapi.dto.RankingDTO;
import org.itacademy.blackjackapi.mapper.PlayerMapper;
import org.itacademy.blackjackapi.service.GameService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final GameService gameService;
    private final PlayerMapper playerMapper;

    @GetMapping("/ranking")
    public Flux<RankingDTO> getRanking() {
        return gameService.getRanking()
                .map(playerMapper::toRankingDto);
    }

    @PutMapping("/{playerId}")
    public Mono<RankingDTO> updatePlayerName(@PathVariable Long playerId, @Valid @RequestBody PlayerNameDTO playerNameDTO) {
        return gameService.updatePlayerName(playerId, playerNameDTO.getName())
                .map(playerMapper::toRankingDto);
    }
}