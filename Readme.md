# ♠️ Reactive BlackJack API (Spring Boot)

This project is a reactive REST API developed with **Java** and **Spring WebFlux** to manage a Blackjack game. The application is designed to be robust, scalable, and non-blocking, handling information across two different databases: **MongoDB** (for game data) and **MySQL** (for player management and rankings).

The project includes full documentation with Swagger, global exception handling, unit tests, and is configured for deployment with Docker and Render.

---

## 🛠️ Core Technologies

* **Framework:** Spring Boot 3
* **Reactive Programming:** Spring WebFlux (Project Reactor)
* **Databases:**
    * Spring Data Reactive MongoDB
    * Spring Data JPA (connected to MySQL)
* **Documentation:** Springdoc OpenAPI (Swagger)
* **Testing:** JUnit 5, Mockito & WebTestClient
* **Containers:** Docker
* **Deployment:** Render & GitHub Actions

---

## 🃏 Features

* **100% Reactive API:** All business logic, controllers, and repositories (MongoDB) use reactive streams (`Mono` and `Flux`).
* **Dual DB Management:** Configured to connect and use both MongoDB and MySQL simultaneously.
* **Global Exception Handling:** A centralized `GlobalExceptionHandler` manages all application errors.
* **Unit Tests:** Test coverage for services and controllers.
* **Interactive Documentation:** Endpoints are documented and testable via Swagger UI.
* **Dockerized:** Ready to be built and run as a Docker container.

---

## 🚀 Local Installation and Execution

To run the application locally, you will need Java (17+ recommended) and running instances of MongoDB and MySQL.

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/your-username/blackjack-api.git](https://github.com/your-username/blackjack-api.git)
    cd blackjack-api
    ```

2.  **Configure Databases:**
    * Ensure your MySQL and MongoDB servers are active.
    * Copy or rename `application.properties.example` to `application.properties` (or your corresponding `yml` profile).
    * Modify the `application.properties` file with your connection credentials:

    ```properties
    # MySQL
    spring.datasource.url=jdbc:mysql://localhost:3306/blackjack_db
    spring.datasource.username=root
    spring.datasource.password=secret
    spring.jpa.hibernate.ddl-auto=update

    # MongoDB
    spring.data.mongodb.uri=mongodb://localhost:27017/blackjack_reactive_db
    ```

3.  **Run the application (with Maven):**
    ```bash
    ./mvnw spring-boot:run
    ```

4.  Once started, the application will be available at `http://localhost:8080`.

---

## 📖 API Documentation (Endpoints)

The complete and interactive API documentation (Swagger) is available at:

* **Swagger UI:** `http://localhost:8080/swagger-ui.html`

### Endpoint Summary

#### 🎲 Games (Game)

* **`POST /game/new`**: Creates a new game.
    * **Body:** `{ "playerName": "String" }`
    * **Response:** `201 Created` with the game information.

* **`GET /game/{id}`**: Gets the details of a specific game.
    * **Path Parameter:** `id` (Game ID).
    * **Response:** `200 OK` with details.

* **`POST /game/{id}/play`**: Makes a move (hit, stand).
    * **Path Parameter:** `id` (Game ID).
    * **Body:** `{ "action": "HIT" }` (or `STAND`, etc., based on business logic).
    * **Response:** `200 OK` with the updated game state.

* **`DELETE /game/{id}/delete`**: Deletes a game.
    * **Path Parameter:** `id` (Game ID).
    * **Response:** `204 No Content`.

#### 🏆 Players & Ranking

* **`GET /ranking`**: Gets the ranking of all players.
    * **Response:** `200 OK` with the list of players and scores.

* **`PUT /player/{playerId}`**: Changes a player's name.
    * **Path Parameter:** `playerId` (Player ID).
    * **Body:** `{ "name": "String" }` (The new name).
    * **Response:** `200 OK` with the updated information.

---

## 🧪 Testing

The project uses JUnit 5 and Mockito for unit testing. To run the tests:

```bash
# With Maven
./mvnw test

# With Gradle
./gradlew test