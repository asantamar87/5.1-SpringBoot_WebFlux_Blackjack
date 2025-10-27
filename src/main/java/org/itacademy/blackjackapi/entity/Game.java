package org.itacademy.blackjackapi.entity;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "games")
public class Game {
    @Id
    private String id;
    private Long playerId;
    private List<Card> playerHand = new ArrayList<>();
    private List<Card> dealerHand = new ArrayList<>();
    private int playerScore = 0;
    private int dealerScore = 0;
    private String status;
}
