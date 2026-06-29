# Adaptive Learning Path Builder — Backend

Spring Boot 3 REST API for managing adaptive learning paths: components catalog, graph persistence, and optional route evaluation.

## Prerequisites

- Java 21
- Maven 3.9+
- MySQL 8 (local) — or use H2 for tests only

## Database setup

Create MySQL database (auto-created if `createDatabaseIfNotExist=true`):

```sql
CREATE DATABASE IF NOT EXISTS learning_path_db;
```

Default credentials in `src/main/resources/application.properties`:

- URL: `jdbc:mysql://localhost:3306/learning_path_db`
- User: `root`
- Password: `1234`

Adjust as needed for your environment.

## Run locally

```bash
cd backend
mvn spring-boot:run
```

API base: [http://localhost:8080](http://localhost:8080)  
Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## API endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/components` | Draggable content for left panel |
| GET | `/api/learning-paths` | List all saved paths |
| POST | `/api/learning-paths` | Create learning path |
| GET | `/api/learning-paths/{id}` | Load path with nodes, edges, rules |
| PUT | `/api/learning-paths/{id}` | Update path |
| DELETE | `/api/learning-paths/{id}` | Delete path |
| POST | `/api/learning-paths/{id}/evaluate` | Evaluate next node from learner context |

## JSON schemas

Contract files live in `src/main/resources/schemas/`:

- `available-content.schema.json` — `GET /api/components` response
- `available-content.example.json` — example components payload
- `learning-path.schema.json` — save/load learning path body
- `learning-path.example.json` — SAT adaptive test example

## Library choices

| Library | Why |
|---------|-----|
| **Spring Boot 3.3** | REST, JPA, validation, test support |
| **MySQL** | Persistent graph storage for local dev |
| **MapStruct** | Entity ↔ DTO mapping |
| **Lombok** | Reduce boilerplate on entities/DTOs |
| **springdoc-openapi** | Interactive API docs |

## Tests

Integration tests use in-memory H2 (`application-test.properties`):

```bash
mvn test
```

## Seed data

`ComponentServiceImpl` returns hardcoded unit/assessment items matching the assessment PDF example. `DataInitializer` seeds the `components` table on startup when empty.
