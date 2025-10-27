# 🃏 Reactive BlackJack API

> A fully **Reactive REST API** for a BlackJack game built with **Spring WebFlux**, **MongoDB**, and **MySQL** — designed for scalability, clean architecture, and cloud deployment.

---

## 🚀 Overview

This project implements a **reactive BlackJack API** that handles game logic, players, and sessions.  
It uses **Spring Boot 3+**, **WebFlux**, and **dual persistence** (MongoDB + MySQL), allowing both reactive data flow and relational consistency.

💡 **Goal:** Build a robust, scalable, and modern API applying reactive programming, best practices, testing, and CI/CD deployment.

---

## 🧰 Technologies

| Category | Stack |
|-----------|--------|
| **Framework** | Spring Boot 3+, Spring WebFlux |
| **Reactive Module** | Project Reactor |
| **Databases** | MongoDB (Reactive) & MySQL (Relational) |
| **Data Access** | Spring Data Reactive MongoDB & Spring Data JPA |
| **Testing** | JUnit 5, Mockito, WebTestClient |
| **Documentation** | Springdoc OpenAPI (Swagger UI) |
| **Containers** | Docker |
| **Deployment** | Render + GitHub Actions |

---

## ✨ Key Features

✅ **Reactive Endpoints** with `Mono` and `Flux`  
✅ **Dual Persistence Layer** — MongoDB for live games, MySQL for players and history  
✅ **Centralized Error Handling** (`@ControllerAdvice`)  
✅ **Swagger UI** for interactive API exploration  
✅ **Unit Tests** with JUnit 5 & Mockito  
✅ **Dockerized** for easy containerization  
✅ **CI/CD** ready with **GitHub Actions + Render**

---

## 💻 Getting Started (Local Setup)

### 1️⃣ Clone the repository
```bash
git clone https://github.com/your-username/blackjack-reactive.git
cd blackjack-reactive
```

### 2️⃣ Configure databases
- Make sure **MongoDB** and **MySQL** are running.
- Create required schemas/tables.
- Update your connection settings in:
  ```
  src/main/resources/application.properties
  ```
  or `.yml` file:
  ```yaml
  spring.data.mongodb.uri=mongodb://localhost:27017/blackjack
  spring.datasource.url=jdbc:mysql://localhost:3306/blackjack
  spring.datasource.username=root
  spring.datasource.password=secret
  ```

### 3️⃣ Build & Run
```bash
mvn clean install
mvn spring-boot:run
```

### 4️⃣ Access the API
```
http://localhost:8080
```

---

## 🧪 Testing

To run all unit and integration tests:

```bash
mvn test
```

Uses:
- **JUnit 5**
- **Mockito**
- **WebTestClient** for reactive endpoint testing.

---

## 📚 API Documentation (Swagger)

Once running, open in your browser:
👉 [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

### 📄 Main Endpoints

#### 🎮 Game
| Method | Endpoint | Description |
|--------|-----------|-------------|
| `POST` | `/game/new` | Create a new game |
| `GET` | `/game/{id}` | Get game details |
| `POST` | `/game/{id}/play` | Make a move (`HIT`, `STAND`) |
| `DELETE` | `/game/{id}/delete` | Delete a game |

#### 🏆 Players & Ranking
| Method | Endpoint | Description |
|--------|-----------|-------------|
| `GET` | `/ranking` | Get all player rankings |
| `PUT` | `/player/{playerId}` | Update player name |

---

## 🐳 Docker (Level 2)

### Build Docker image
```bash
docker build -t yourusername/blackjack-api:latest .
```

### Run container
```bash
docker run -p 8080:8080   -e SPRING_DATA_MONGODB_URI=mongodb://host.docker.internal:27017/blackjack   -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/blackjack   -e SPRING_DATASOURCE_USERNAME=root   -e SPRING_DATASOURCE_PASSWORD=secret   --name blackjack-app   yourusername/blackjack-api:latest
```

### Push to Docker Hub
```bash
docker login
docker push yourusername/blackjack-api:latest
```

---

## ☁️ Deployment (Level 3)

### Option 1 — Manual Render Deployment
1. Go to [Render Dashboard](https://render.com).
2. Create **New Web Service** → **Deploy existing image from registry**.
3. Set image:
   ```
   yourusername/blackjack-api:latest
   ```
4. Add environment variables for MongoDB & MySQL.
5. Click **Create Web Service** 🚀

---

### Option 2 — CI/CD with GitHub Actions

Workflow file:
```
.github/workflows/deploy-to-render.yml
```

#### 🔐 Required GitHub Secrets:
| Name | Description |
|------|--------------|
| `DOCKERHUB_USERNAME` | Your Docker Hub username |
| `DOCKERHUB_TOKEN` | Docker Hub access token |
| `RENDER_SERVICE_ID` | Render service ID |
| `RENDER_API_KEY` | Render API key |
| *(Optional)* `GH_TOKEN` | GitHub Packages access token |

#### ⚙️ How it works:
1. Every `push` to `main` triggers the workflow.
2. Builds and pushes the new Docker image.
3. Notifies Render to redeploy the latest version automatically.

---

## 🧩 Project Structure (Simplified)

```
src/
 ├── main/
 │   ├── java/com/itacademy/blackjack
 |   │   │   ├── BlackJackApplication.java  # Main Spring Boot App
 │   │   ├── controller/        # REST Controllers
 │   │   ├── service/           # Reactive Services
 │   │   ├── repository/        # Mongo & MySQL Repos
 │   │   ├── mapper/            # MapStruct Mappers
 │   │   └── model/             # Entities & DTOs
 |   |   ├── exception/         # Custom Exceptions & Handlers
 |   |   |── config/            # App Configurations 
 |   |   └── dto/              # Data Transfer Objects
 │   └── resources/
 │       └── application.yml    # Config
 ├── test/                      # Unit & Integration Tests
 └── Dockerfile
```

---

## ❤️ Author

**Aldo Santa María**  
🌐 [GitHub Profile](https://github.com/asantamar87)

---

> “Reactive is not just about performance — it’s about designing systems that flow.” 🌊
