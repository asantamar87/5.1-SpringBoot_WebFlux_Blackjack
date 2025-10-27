package org.itacademy.blackjackapi.mapper;

import org.itacademy.blackjackapi.entity.Game;
import org.itacademy.blackjackapi.dto.GameResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GameMapper {
    GameResponseDTO toDto(Game game);
}