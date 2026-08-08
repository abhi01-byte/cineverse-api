# 🎬 CineVerse API — Spring Boot Assignment #1

A **production-ready Movie Management REST API** built with **Spring Boot 3** covering the concepts
taught from Day 1 to Day 21 (excluding Spring Security): JPA repositories, bean validation, DTOs,
layered architecture, constructor injection, global exception handling and Swagger/OpenAPI documentation.

---

## 🚀 Tech Stack

| Technology | Purpose |
|-----------|---------|
| Java 17+ | Language |
| Spring Boot 3.3 | Framework |
| Spring Web | REST controllers |
| Spring Data JPA | Persistence |
| Bean Validation (Hibernate Validator) | `@NotBlank`, `@Min`, `@DecimalMin`, `@DecimalMax`, `@Valid` |
| MySQL | Production database |
| H2 (dev profile) | In-memory DB for zero-setup local runs |
| springdoc-openapi | Swagger UI / OpenAPI docs |

---

## 📂 Project Structure

```
cineverse-api/
├── pom.xml
├── postman/
│   └── CineVerse_API.postman_collection.json
└── src/main/java/com/cineverse/
    ├── CineVerseApiApplication.java     # main entry point
    ├── controller/
    │   └── MovieController.java         # all REST endpoints
    ├── service/
    │   ├── MovieService.java            # interface
    │   └── impl/MovieServiceImpl.java   # business logic
    ├── repository/
    │   └── MovieRepository.java         # JpaRepository
    ├── entity/
    │   └── Movie.java                   # JPA entity + validation
    ├── dto/
    │   ├── MovieRequestDto.java         # input (validated)
    │   └── MovieResponseDto.java        # output
    ├── exception/
    │   ├── MovieNotFoundException.java
    │   ├── GlobalExceptionHandler.java  # @RestControllerAdvice
    │   └── ApiError.java
    └── config/
        ├── OpenAPIConfig.java           # Swagger config
        └── DataSeeder.java              # seeds sample data (H2 profile only)
```

---

## ▶️ How to Run

### Option A — Quick run with H2 (no MySQL needed)
```bash
cd cineverse-api
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```
The app seeds 10 sample movies automatically. H2 console: `http://localhost:8080/h2-console`
(`jdbc:h2:mem:testdb`, user `sa`, no password).

### Option B — Run with MySQL (for submission)
1. Create the database:
   ```sql
   CREATE DATABASE cineverse_db;
   ```
2. Edit `src/main/resources/application.properties` and set your MySQL **username** and **password**:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```
3. Run:
   ```bash
   mvn spring-boot:run
   ```

### Build the executable jar
```bash
mvn clean package
java -jar target/cineverse-api-0.0.1-SNAPSHOT.jar
```

---

## 🔗 Useful URLs

| Resource | URL |
|----------|-----|
| Swagger UI | http://localhost:8080/swagger-ui.html |
| OpenAPI JSON spec | http://localhost:8080/v3/api-docs |
| App health check | http://localhost:8080/movies |

---

## 📡 API Reference

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/movies` | Create a movie (validated body) |
| GET | `/movies` | Get all movies (optional `page`, `size`, `sortBy`) |
| GET | `/movies/{id}` | Get one movie by id |
| PUT | `/movies/{id}` | Update a movie |
| DELETE | `/movies/{id}` | Delete a movie |
| GET | `/movies/genre/{genre}` | Movies by genre |
| GET | `/movies/language/{language}` | Movies by language |
| GET | `/movies/director/{director}` | Movies by director |
| GET | `/movies/rating/{rating}` | Movies by exact rating (0.0–10.0) |
| GET | `/movies/year/{year}` | Movies by release year (≥1900) |
| GET | `/movies?page=0&size=5` | Paginated movies |
| GET | `/movies?sortBy=rating` | Sorted movies |
| GET | `/movies?page=0&size=5&sortBy=title` | Paginated + sorted |
| GET | `/movies/search?title=Avengers` | 🔥 Search by title fragment |
| GET | `/movies/top-rated` | 🔥 Top 10 movies by rating |
| GET | `/movies/latest` | 🔥 10 latest movies by release year |
| GET | `/movies/count/genre/{genre}` | 🔥 Count movies in a genre |

> 🔥 = Bonus challenge endpoints

### Example request body (POST / PUT)
```json
{
  "title": "Inception",
  "genre": "Sci-Fi",
  "language": "English",
  "releaseYear": 2010,
  "rating": 8.8,
  "duration": 148,
  "director": "Christopher Nolan"
}
```

---

## ✅ Validation Rules (Movie entity)

| Field | Type | Rule |
|-------|------|------|
| id | Long | Auto-generated |
| title | String | `@NotBlank` |
| genre | String | `@NotBlank` |
| language | String | `@NotBlank` |
| releaseYear | Integer | `@Min(1900)` |
| rating | Double | `@DecimalMin(0.0)`, `@DecimalMax(10.0)` |
| duration | Integer | `@Min(1)` |
| director | String | `@NotBlank` |

---

## 🛡️ Global Exception Handling

`GlobalExceptionHandler` (`@RestControllerAdvice`) maps exceptions to clean JSON:

| Exception | HTTP Status | Example |
|-----------|-------------|---------|
| `MovieNotFoundException` | 404 | `GET /movies/999` |
| `MethodArgumentNotValidException` | 400 | blank title, rating > 10 |
| `IllegalArgumentException` | 400 | `?sortBy=foo`, `rating/50` |
| `ConstraintViolationException` | 400 | query param violations |
| `MethodArgumentTypeMismatchException` | 400 | `GET /movies/abc` |
| `HttpMessageNotReadableException` | 400 | malformed JSON |
| `Exception` (generic) | 500 | unexpected errors |

---

## 🧩 Key Design Decisions

- **Constructor injection** everywhere (no field `@Autowired`), as required.
- **DTO layer** — requests (`MovieRequestDto`) and responses (`MovieResponseDto`) are separate from the entity.
- **Service interface + implementation** for clean layering and testability.
- **`Sort` built safely** — only whitelisted fields can be used in `sortBy`, otherwise a 400 is returned.
- **Pagination** uses Spring Data's `Pageable` (JSON structure follows Spring's `Page` shape).
- **H2 dev profile** so the project runs instantly; **MySQL** is the production default for submission.

---

## 🧪 Testing

```bash
mvn test
```
Runs 5 integration tests (`MovieControllerTest`) against the in-memory H2 database covering
create, read, update, delete, validation failures, 404 handling and invalid sort fields.

---

## 📸 Submission Requirements Checklist

- [x] Complete Spring Boot project
- [ ] **GitHub repository link** — push this folder to a GitHub repo (see below)
- [ ] **MySQL database screenshot** — run with MySQL, open MySQL Workbench / CLI and screenshot the `movies` table rows
- [ ] **Swagger UI screenshot** — open `http://localhost:8080/swagger-ui.html` and screenshot it
- [ ] **Postman Collection** — import `postman/CineVerse_API.postman_collection.json` into Postman
- [x] **README.md**

### Pushing to GitHub
```bash
cd cineverse-api
git init
git add .
git commit -m "CineVerse API - Spring Boot Assignment #1"
git branch -M main
git remote add origin https://github.com/<your-username>/cineverse-api.git
git push -u origin main
```

### Taking the screenshots
1. **MySQL:** run the app with MySQL, add a few movies, open MySQL Workbench → select `cineverse_db` → the `movies` table → screenshot.
2. **Swagger UI:** while the app runs, open `http://localhost:8080/swagger-ui.html`, expand the *Movie Controller* section to show the endpoints, and screenshot.

---

## 📜 License
MIT
