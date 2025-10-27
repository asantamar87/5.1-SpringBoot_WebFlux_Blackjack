package org.itacademy.blackjackapi.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlayerNameDTO {
    @NotBlank(message = "Player name cannot be blank")
    private String name;
}