# Smart Queue Management System

A full-stack hospital queue management system that replaces physical waiting lines with digital tokens. Patients join a department queue remotely, track their live position and estimated wait time, and get notified the moment they're called — while staff manage the queue from a dedicated dashboard.

Built to demonstrate real backend architecture: layered design, JWT authentication with role-based access control, relational data modeling, and a priority-queue algorithm that handles emergency cases correctly — not just basic CRUD.

## Features

- **Multi-hospital, multi-department support** — 15 seeded hospitals across major Indian cities, each with multiple departments
- **Smart token generation** — auto-numbered per department per day (e.g. `C-01`, `C-02`)
- **Emergency-priority queue** — emergency tokens are automatically served ahead of regular tokens, while regular tokens are still served oldest-first among themselves
- **Live wait-time estimation** — calculated from a patient's queue position and the department's average service time
- **JWT authentication** — secure register/login with hashed passwords (BCrypt)
- **Role-based access control** — `PATIENT` and `STAFF` roles enforced at the API level, not just hidden in the UI
- **Patient dashboard** — logged-in patients can view their own active tokens with live status polling and browser notifications when they're called
- **Staff dashboard** — call next patient (priority-aware), mark tokens complete

## Tech Stack

**Backend**
- Java 17, Spring Boot
- Spring Data JPA / Hibernate
- Spring Security + JWT (jjwt)
- MySQL
- Maven

**Frontend**
- React
- React Router
- Fetch API with polling for live updates
- Browser Notifications API

## Architecture

Controller  →  Service  →  Repository  →  MySQL
   (REST API)   (business logic)  (data access)

### Entity Relationships


Hospital  1 ──── * Department  1 ──── * Token  * ──── 1 User


- A `Hospital` has many `Department`s
- A `Department` has many `Token`s
- A `Token` belongs to one `User` (the patient who created it)

## Core Logic Highlights

**Emergency-priority queue** — the "next patient to call" query sorts by emergency status first, then by creation time, so the algorithm handles priority entirely at the query level rather than in application code:

```java
List<Token> findByDepartmentAndStatusOrderByIsEmergencyDescCreatedAtAsc(
    Department department, TokenStatus status);
```

**Wait-time estimation** — calculated from a patient's actual position in that same priority-sorted queue, multiplied by the department's average service time, so estimates reflect real queue order rather than raw arrival order.

**JWT security** — stateless authentication via signed tokens; protected endpoints (`/next`, `/complete`) require the `STAFF` role, verified through a custom `JwtAuthFilter` on every request.

## API Overview

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/hospitals?city={city}` | Public |
| GET | `/api/departments/hospital/{hospitalId}` | Public |
| POST | `/api/departments/{id}/tokens` | Authenticated |
| GET | `/api/tokens/my` | Authenticated |
| GET | `/api/tokens/{id}/wait-time` | Public |
| PUT | `/api/departments/{id}/next` | Staff only |
| PUT | `/api/tokens/{id}/complete` | Staff only |

## Setup

### Backend

```bash
git clone https://github.com/YOUR-USERNAME/smart-queue-backend.git
cd smart-queue-backend
```

Create a database:
```sql
CREATE DATABASE hospital_queue_db;
```

Configure `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_queue_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.sql.init.mode=never
```

Run:
```bash
./mvnw spring-boot:run
```

Backend runs on `http://localhost:8080`.

> Note: `data.sql` (15 seeded hospitals) is provided but not auto-run on every startup to avoid duplicate inserts. Run it manually once against your database after the tables are created.

### Frontend

```bash
git clone https://github.com/YOUR-USERNAME/smart-queue-frontend.git
cd smart-queue-frontend
npm install
npm run dev
```

Frontend runs on `http://localhost:5174` (or similar, check terminal output).

## What I'd Improve Next

- Deploy to a live URL (Render + Aiven MySQL)
- Add doctor-level scheduling within departments
- Real-time updates via WebSocket instead of polling
- SMS/email notifications alongside in-app alerts

## Author
B Madhulika
