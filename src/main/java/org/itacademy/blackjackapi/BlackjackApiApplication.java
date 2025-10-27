package org.itacademy.blackjackapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile; // <-- Importar
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@SpringBootApplication
@Profile({"!test", "!test"})
@EnableR2dbcRepositories(basePackages = "org.itacademy.blackjackapi.repository.mysql")
@EnableReactiveMongoRepositories(basePackages = "org.itacademy.blackjackapi.repository.mongo")
public class BlackjackApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BlackjackApiApplication.class, args);
    }
}