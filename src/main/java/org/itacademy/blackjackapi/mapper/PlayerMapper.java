package org.itacademy.blackjackapi.mapper;

import org.itacademy.blackjackapi.entity.Player;
import org.itacademy.blackjackapi.dto.RankingDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PlayerMapper {
    RankingDTO toRankingDto(Player player);
}