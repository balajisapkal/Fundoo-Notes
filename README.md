# 📝 Fundoo Notes

A production-style, full-stack note-taking application built with **Spring Boot** and **React**.  
Inspired by Google Keep — enabling users to create, organize, and manage personal notes through a clean REST API and modern frontend.

---

## 🏗️ Architecture

```
Frontend (React + Vite)  ←→  Backend (Spring Boot)  ←→  MySQL
                                     ↕
                              Redis (Cache + Tokens)
                                     ↕
                            RabbitMQ (Event-Driven)
```

---

## 🛠️ Prerequisites

| Tool        | Version  |
|-------------|----------|
| Java        | 21+      |
| Maven       | 3.8+     |
| MySQL       | 8.0+     |
| Redis       | 7.0+     |
| RabbitMQ    | 3.12+    |
| Node.js     | 18+      |
| npm         | 9+       |

---

## 🚀 Build & Run Instructions

### 1. Start Infrastructure

**Redis** (Windows — use Redis for Windows or WSL):
```bash
redis-server
```

**RabbitMQ** (Windows):
```bash
# Start RabbitMQ service from Windows Services, or via Chocolatey:
rabbitmq-server start
```

**MySQL** — make sure it's running and create the database:
```sql
CREATE DATABASE IF NOT EXISTS fundoo_notes;
```

---

### 2. Backend Setup

```bash
# Clone the repo (if not already done)
git clone https://github.com/BL-Balaji/Fundoo-Notes.git
cd Fundoo-Notes

# Set environment variables (Windows PowerShell)
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your_mysql_password"
$env:JWT_SECRET  = "YourSecureSecretKeyAtLeast32CharsLong"

# Run the backend
./mvnw spring-boot:run
# Backend starts at: http://localhost:8080
```

> **Note:** The default DB password in `application.properties` is `changeme`.  
> Override it via the `DB_PASSWORD` environment variable or create `src/main/resources/application-local.properties`.

---

### 3. Frontend Setup

```bash
cd frontend
npm install
npm run dev
# Frontend starts at: http://localhost:5173
```

---

### 4. Open in Browser

Navigate to **http://localhost:5173** → Register → Login → Dashboard

---

## 🔌 API Endpoints (17 total)

### User Endpoints
| Method | Endpoint                        | Description              |
|--------|---------------------------------|--------------------------|
| POST   | `/api/users/register`           | Register new user        |
| POST   | `/api/users/login`              | Login, get JWT           |
| POST   | `/api/users/forgot-password`    | Request OTP              |
| POST   | `/api/users/reset-password`     | Reset with OTP           |
| POST   | `/api/users/logout`             | Blacklist token          |

### Note Endpoints *(require Authorization header)*
| Method | Endpoint                        | Description              |
|--------|---------------------------------|--------------------------|
| POST   | `/api/notes`                    | Create note              |
| GET    | `/api/notes`                    | Get all notes            |
| PATCH  | `/api/notes/{id}/pin`           | Pin                      |
| PATCH  | `/api/notes/{id}/unpin`         | Unpin                    |
| PATCH  | `/api/notes/{id}/archive`       | Archive                  |
| PATCH  | `/api/notes/{id}/unarchive`     | Unarchive                |
| PATCH  | `/api/notes/{id}/trash`         | Trash                    |
| PATCH  | `/api/notes/{id}/restore`       | Restore                  |

### Reminder Endpoints
| Method | Endpoint           | Description              |
|--------|--------------------|--------------------------|
| POST   | `/api/reminders`   | Create reminder          |
| GET    | `/api/reminders`   | Get all reminders        |

### Batch Endpoints
| Method | Endpoint                              | Description    |
|--------|---------------------------------------|----------------|
| POST   | `/api/admin/batch/import-notes`       | Import CSV     |
| GET    | `/api/admin/batch/status/{id}`        | Job status     |

---

## 📦 Project Structure

```
Fundoo-Notes/
├── src/main/java/com/fundoonotes/
│   ├── FundooNotesApplication.java
│   ├── aspect/          # AOP: logging & performance
│   ├── batch/           # Spring Batch: CSV import
│   ├── cache/           # Redis: token cache service
│   ├── config/          # Security (CORS), RabbitMQ, Redis
│   ├── controller/      # REST: User, Note, Reminder, Batch
│   ├── dto/             # Request / Response / Event DTOs
│   ├── entity/          # User, Note, Reminder
│   ├── exception/       # Global handler + 8 custom exceptions
│   ├── mapper/          # Entity ↔ DTO conversion
│   ├── messaging/       # RabbitMQ publisher + 4 consumers
│   ├── repository/      # Spring Data JPA repositories
│   ├── security/        # JWT + TokenValidationService
│   └── service/         # Interfaces + implementations
├── src/main/resources/
│   └── application.properties
├── frontend/
│   ├── src/
│   │   ├── components/  # Navbar, Sidebar, NoteCard, NoteEditor, NoteList
│   │   ├── hooks/       # useAuth, useNotes
│   │   ├── pages/       # Login, Register, Dashboard, Archive, Trash, Reminder
│   │   ├── router/      # AppRoutes
│   │   ├── services/    # authService, noteService, reminderService
│   │   └── utils/       # apiClient, token, validators
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
├── pom.xml
└── README.md
```

---

## 🔐 Token Flow

1. User logs in → backend returns JWT token  
2. Frontend stores token in `localStorage`  
3. Axios interceptor attaches token to every request (`Authorization` header)  
4. Backend validates token via `TokenValidationService`  
5. On logout → token blacklisted in Redis for remaining TTL  
6. On 401 response → interceptor clears token, redirects to `/login`

---

## ⚙️ Environment Variables

| Variable          | Default                                      | Description                |
|-------------------|----------------------------------------------|----------------------------|
| `DB_USERNAME`     | `root`                                       | MySQL username             |
| `DB_PASSWORD`     | `changeme`                                   | MySQL password             |
| `JWT_SECRET`      | `OverrideThisWithASecureSecretInProduction`   | JWT signing secret (32+ chars) |
| `JWT_EXPIRATION`  | `3600000`                                    | Token TTL in milliseconds  |
| `RABBITMQ_HOST`   | `localhost`                                  | RabbitMQ host              |
| `REDIS_HOST`      | `localhost`                                  | Redis host                 |

---

## 📄 License

Developed for educational purposes as part of the BridgeLabz training program.
