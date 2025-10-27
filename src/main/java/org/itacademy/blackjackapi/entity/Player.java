package org.itacademy.blackjackapi.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@Table("player")
public class Player {

    @Id
    private Long id;
    private String name;
    private int wins = 0;

    public Player(String name) {
        this.name = name;
    }
}