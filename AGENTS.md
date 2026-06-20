# AGENTS.md

## Project Overview
School Fee Management Chatbot — Spring Boot + AI-powered web app for querying fee, student, and payment data via natural language.

## Tech Stack
- Java 21, Spring Boot 3.5.3, Spring Data JPA, H2/MySQL
- Thymeleaf, Bootstrap 5, Chart.js, Marked.js
- LM Studio (OpenAI-compatible local LLM)

## Key Commands
```bash
mvn spring-boot:run          # Start server on port 8080
mvn clean compile            # Build
```

## Architecture
- **Controllers:** `PageController` (serves chat.html), `ChatController` (REST API)
- **Services:** `LmStudioService` (AI chat + fallback), `AnalyticsService` (DB stats)
- **Models:** `Fee`, `Student`, `Payment` entities with JPA repositories
- **DataSeeder:** Seeds 17 fees, 20 students, 45 payments on startup

## API Endpoints
| Method | Path | Description |
|--------|------|-------------|
| GET | `/` | Chat UI (Thymeleaf) |
| POST | `/api/chat` | AI chat `{"message":"..."}` |
| GET | `/api/stats` | Dashboard stats (no AI) |
| GET | `/api/fees` | All fee types |
| GET | `/api/students` | All students |
| GET | `/api/payments` | All payments |
| GET | `/h2-console` | DB console (JDBC: `jdbc:h2:mem:fee_db`) |
| GET | `/report/` | Project documentation pages |

## Key Details
- LM Studio endpoint: `http://localhost:1234/v1/chat/completions`
- Model: configurable via `application.properties` (`lmstudio.model`)
- Falls back to database-only answers when LM Studio is unreachable
- H2 in-memory database (MySQL connector available for production)
