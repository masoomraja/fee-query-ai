<div align="center">

# School Fee Management Chatbot 🎓🤖

**An intelligent Spring Boot chatbot that answers fee, student, and payment queries using natural language — powered by a local LLM.**

![Java](https://img.shields.io/badge/Java-21-%23ED8B00?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.3-%236DB33F?logo=springboot)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-%23005F0F?logo=thymeleaf)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-%237952B3?logo=bootstrap)
![License](https://img.shields.io/badge/license-MIT-blue)

<br/>

[✨ Features](#features) • [🚀 Quick Start](#quick-start) • [🏗️ Architecture](#architecture) • [📚 API Docs](#api-endpoints) • [📊 Dashboard](#dashboard) • [🛠️ Tech Stack](#tech-stack)

</div>

---

## Features ✨

| Feature | Description |
|---------|-------------|
| **💬 AI Chat** | Ask questions in plain English — *"show pending fees"*, *"who hasn't paid tuition?"* |
| **📊 Live Dashboard** | Real-time stats: fee categories, student counts, payment summaries |
| **📈 Chart Visualizations** | Pie & bar charts rendered via Chart.js for fee breakdowns and trends |
| **🎯 Smart Fallback** | Works even without LM Studio — answers directly from the database |
| **👨‍🎓 School Data Model** | 17 fee types, 20 students, 45 payment records pre-loaded |
| **🌙 Dark Mode** | Full dark theme with blue accent palette |
| **🛢️ H2 Console** | Built-in database console for direct SQL queries |

## Quick Start 🚀

### Prerequisites
- **Java 21+** and **Maven 3.9+**
- **LM Studio** (optional) — [Download](https://lmstudio.ai/) and load a model

### Run the App

```bash
# Clone & start
git clone <your-repo-url>
cd springboot-fee-chatbot
mvn spring-boot:run
```

```
Seeded 17 fees, 20 students, 45 payments.
Tomcat started on port 8080 (http)
```

Open **http://localhost:8080** in your browser.

### Connect LM Studio (Optional)

1. Open LM Studio, load a model, and start the local server (default: port 1234)
2. The app automatically detects and uses it for natural language responses
3. Without LM Studio, the chatbot answers from the database directly

---

## Architecture 🏗️

```
┌─────────────────┐     ┌──────────────────┐     ┌──────────────┐
│   Browser       │────▶│  Spring Boot     │────▶│  LM Studio   │
│   (Bootstrap 5) │     │  (Port 8080)     │     │  (Port 1234) │
│   Chart.js      │◀────│  Controllers     │◀────│  Local LLM   │
│   Marked.js     │     │  Services        │     └──────────────┘
└─────────────────┘     │  JPA Repos       │
                         │  H2 / MySQL     │
                         └──────────────────┘
```

**Three-tier layout:**
- **Presentation:** Thymeleaf template + vanilla JS (chat.html)
- **Business Logic:** `LmStudioService` (AI), `AnalyticsService` (DB stats)
- **Data:** JPA entities (`Fee`, `Student`, `Payment`) + H2 in-memory DB

## API Endpoints 📚

| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/` | Chat UI (Thymeleaf) |
| **POST** | `/api/chat` | AI chat — `{"message":"show pending fees"}` |
| **GET** | `/api/stats` | Dashboard analytics (no AI needed) |
| **GET** | `/api/fees` | All fee types |
| **GET** | `/api/students` | All students |
| **GET** | `/api/payments` | All payment records |
| **GET** | `/h2-console` | Database console |

**Chat example:**
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message":"show fee breakdown by category"}'
```

## Dashboard 📊

The left panel shows:
- **Fee Stats** — Total fees, count, average
- **Category Breakdown** — Visual bars with amounts per category
- **Student Overview** — Total and active student counts
- **Payment Summary** — Collected vs pending amounts
- **Fee List** — All fee types with amounts

Charts automatically appear in a modal when you ask data visualization questions.

## Tech Stack 🛠️

**Backend** | **Frontend** | **AI** | **Tools**
---|---|---|---
Java 21 | Bootstrap 5.3 | LM Studio | Maven 3.9
Spring Boot 3.5.3 | Chart.js 4.4 | OpenAI-Compatible API | IntelliJ IDEA
Spring Data JPA | Marked.js 15 | Local LLM | Git
H2 / MySQL | Bootstrap Icons | — | —
Thymeleaf 3.1 | Mermaid.js | — | —

## Project Structure 📁

```
src/
├── main/
│   ├── java/com/example/feebot/
│   │   ├── config/DataSeeder.java        # Seeds 17 fees, 20 students, 45 payments
│   │   ├── controller/
│   │   │   ├── ChatController.java       # REST API endpoints
│   │   │   └── PageController.java       # Serves chat.html
│   │   ├── model/
│   │   │   ├── Fee.java                  # Fee type entity
│   │   │   ├── Student.java              # Student entity
│   │   │   └── Payment.java              # Payment record entity
│   │   ├── repo/                         # JPA repositories
│   │   └── service/
│   │       ├── AnalyticsService.java     # DB statistics & aggregations
│   │       └── LmStudioService.java      # AI chat + fallback handler
│   └── resources/
│       ├── static/report/                # Project documentation
│       ├── templates/chat.html           # Main UI (Bootstrap 5)
│       └── application.properties        # Config
└── pom.xml
```

## Documentation 📖

Full project report with architecture diagrams, code walkthrough, data flow, and API reference:
- **http://localhost:8080/report/index.html**
- Code walkthrough, Mermaid.js sequence diagrams, endpoint docs

## License 📄

MIT

---

<div align="center">
  <sub>Built with 💙 using Spring Boot 3.5.3 & Java 21</sub>
</div>
