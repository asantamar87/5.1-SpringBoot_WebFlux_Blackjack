CREATE TABLE IF NOT EXISTS player (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      name VARCHAR(255) NOT NULL UNIQUE,
    wins INT DEFAULT 0
    );