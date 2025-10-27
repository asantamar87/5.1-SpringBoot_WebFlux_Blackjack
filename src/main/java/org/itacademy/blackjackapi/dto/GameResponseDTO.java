package org.itacademy.blackjackapi.dto;


import org.itacademy.blackjackapi.entity.Card;
import lombok.Data;
import java.util.List;

@Data
public class GameResponseDTO {
    private String id;
    private Long playerId;
    private List<Card> playerHand;
    private List<Card> dealerHand;
    private int playerScore;
    private int dealerScore;
    private String status;
}