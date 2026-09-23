# Requirements Specification — EduPulse School Management System

## 1. Problem Statement

Schools and educational institutions manage large volumes of data across student
profiles, attendance records, and academic results. Traditional paper-based or
monolithic systems are difficult to scale, maintain, and extend. This project
designs and implements a **cloud-ready, microservices-based School Management
Information System (SMIS)** that separates each domain into independently
deployable services, securing all communication with JWT-based authentication
and routing every external request through a single, hardened API gateway.

---

## 2. System Scope

The system covers the following domains:

| Domain              | Description                                             |
|---------------------|---------------------------------------------------------|
| Authentication      | Secure user registration, login, and JWT issuance       |
| Student Management  | CRUD operations on student profiles                     |
| Attendance Tracking | Daily PRESENT / ABSENT marking per student              |
| Result Management   | Internal + External marks with auto-grade calculation   |

Out of scope (future phases): timetable scheduling, fee management,
parent portal, SMS/email notifications, and document uploads.

---

## 3. Actors and Roles

| Actor     | Role Constant          | Description                                                  |
|-----------|------------------------|--------------------------------------------------------------|
| Admin     | `ADMIN`                | Full control over all resources including user accounts      |
| Faculty   | `FACULTY` / `TEACHER`  | Can read students and mark/update attendance and results     |

---

## 4. Functional Requirements

### 4.1 Authentication (AUTH)

| ID     | Requirement                                                                 |
|--------|-----------------------------------------------------------------------------|
| FR-01  | The system SHALL allow any visitor to register with a username, password, and role |
| FR-02  | Registration SHALL reject duplicate usernames with HTTP 409 Conflict        |
| FR-03  | Registration SHALL return a signed JWT on success                           |
| FR-04  | The system SHALL authenticate users via username and password               |
| FR-05  | Login SHALL reject mismatched role type with HTTP 403 Forbidden             |
| FR-06  | Login SHALL reject wrong credentials with HTTP 401 Unauthorized             |
| FR-07  | Passwords SHALL be stored as BCrypt hashes, never in plaintext              |
| FR-08  | The system SHALL support JWT token refresh before expiry                    |
| FR-09  | The system SHALL provide a token validation endpoint for health checks      |
| FR-10  | JWT tokens SHALL embed the user role as a custom claim named `role`         |

### 4.2 Student Management (STUDENT)

| ID     | Requirement                                                                 |
|--------|-----------------------------------------------------------------------------|
| FR-11  | Admins SHALL be able to create, read, update, and delete student profiles   |
| FR-12  | Faculty SHALL be able to read student profiles (GET only)                   |
| FR-13  | Each student SHALL have: name, class, and section fields                    |
| FR-14  | All student fields SHALL be validated as non-blank on create and update     |
| FR-15  | The system SHALL expose `GET /api/students/{id}/exists` for inter-service validation |

### 4.3 Attendance Management (ATTENDANCE)

| ID     | Requirement                                                                 |
|--------|-----------------------------------------------------------------------------|
| FR-16  | Admins and Faculty SHALL be able to create and update attendance records    |
| FR-17  | Only Admins SHALL be able to delete attendance records                      |
| FR-18  | Each attendance record SHALL contain: studentId, date, and status (PRESENT or ABSENT) |
| FR-19  | The system SHALL reject attendance records for non-existent students        |
| FR-20  | The system SHALL support retrieval of all attendance records for a student  |

### 4.4 Result Management (RESULT)

| ID     | Requirement                                                                 |
|--------|-----------------------------------------------------------------------------|
| FR-21  | Admins and Faculty SHALL be able to create and update result records        |
| FR-22  | Only Admins SHALL be able to delete result records                          |
| FR-23  | Each result SHALL contain: studentId, subject, internalMarks (0–40), externalMarks (0–60) |
| FR-24  | Total marks SHALL be auto-computed as internalMarks + externalMarks         |
| FR-25  | Grade SHALL be auto-computed: A+(≥90), A(≥80), B(≥70), C(≥60), D(≥50), F(<50) |
| FR-26  | The system SHALL reject result records for non-existent students            |
| FR-27  | The system SHALL provide a per-student result summary endpoint              |

---

## 5. Non-Functional Requirements

| ID     | Category        | Requirement                                                            |
|--------|-----------------|------------------------------------------------------------------------|
| NFR-01 | Security        | All non-auth endpoints SHALL require a valid JWT                       |
| NFR-02 | Security        | JWT secret SHALL be externalised via environment variable `JWT_SECRET` |
| NFR-03 | Security        | CORS SHALL restrict origins to the configured frontend URL             |
| NFR-04 | Security        | The API gateway SHALL enforce rate limiting (60 req/min per IP)        |
| NFR-05 | Scalability     | Each service SHALL be independently deployable and horizontally scalable|
| NFR-06 | Scalability     | Service discovery SHALL use Eureka so instances can scale dynamically  |
| NFR-07 | Availability    | Inter-service calls SHALL use circuit breakers with defined fallbacks  |
| NFR-08 | Observability   | All services SHALL expose `/actuator/health` for monitoring            |
| NFR-09 | Observability   | The gateway SHALL log every request with method, path, status, and latency |
| NFR-10 | Maintainability | Each service SHALL be self-contained with its own configuration        |
| NFR-11 | Performance     | Feign inter-service calls SHALL have a 3-second connect and 5-second read timeout |
| NFR-12 | Statelessness   | No server-side session SHALL be created; authentication is stateless JWT |

---

## 6. Use Cases by Actor

### Admin

| Use Case                   | Endpoint(s)                                    |
|----------------------------|------------------------------------------------|
| Register a new user        | POST /api/auth/register                        |
| Login                      | POST /api/auth/login                           |
| Refresh token              | POST /api/auth/refresh                         |
| View all students          | GET /api/students                              |
| Add student                | POST /api/students                             |
| Edit student               | PUT /api/students/{id}                         |
| Delete student             | DELETE /api/students/{id}                      |
| Mark attendance            | POST /api/attendance                           |
| Edit attendance            | PUT /api/attendance/{id}                       |
| Delete attendance          | DELETE /api/attendance/{id}                    |
| View attendance            | GET /api/attendance, GET /api/attendance/student/{id} |
| Enter results              | POST /api/results                              |
| Edit results               | PUT /api/results/{id}                          |
| Delete results             | DELETE /api/results/{id}                       |
| View results               | GET /api/results, GET /api/results/student/{id} |

### Faculty / Teacher

| Use Case                   | Endpoint(s)                                    |
|----------------------------|------------------------------------------------|
| Login                      | POST /api/auth/login                           |
| Refresh token              | POST /api/auth/refresh                         |
| View students              | GET /api/students, GET /api/students/{id}      |
| Mark attendance            | POST /api/attendance                           |
| Edit attendance            | PUT /api/attendance/{id}                       |
| View attendance            | GET /api/attendance, GET /api/attendance/student/{id} |
| Enter results              | POST /api/results                              |
| Edit results               | PUT /api/results/{id}                          |
| View results               | GET /api/results, GET /api/results/student/{id} |

---

## 7. Entity Descriptions

### User
```
users
├── id          BIGINT  PK AUTO_INCREMENT
├── username    VARCHAR UNIQUE NOT NULL
├── password    VARCHAR NOT NULL  (BCrypt hash)
└── role        ENUM(ADMIN, FACULTY, TEACHER) NOT NULL
```

### Student
```
students
├── student_id  BIGINT  PK AUTO_INCREMENT
├── name        VARCHAR NOT NULL
├── class_name  VARCHAR NOT NULL
└── section     VARCHAR NOT NULL
```

### Attendance
```
attendance
├── attendance_id  BIGINT  PK AUTO_INCREMENT
├── student_id     BIGINT  NOT NULL  (logical FK → students.student_id)
├── date           DATE    NOT NULL
└── status         ENUM(PRESENT, ABSENT) NOT NULL
```

### Result
```
results
├── result_id       BIGINT  PK AUTO_INCREMENT
├── student_id      BIGINT  NOT NULL  (logical FK → students.student_id)
├── subject         VARCHAR NOT NULL
├── internal_marks  INT     (0–40)
├── external_marks  INT     (0–60)
└── marks           INT     (auto: internal + external, 0–100)
```

---

## 8. System Architecture

```
Browser / Mobile Client
         │
         ▼
  API Gateway :8080
  ├── JWT Verification (GlobalFilter, order=-100)
  ├── Rate Limiter     (GlobalFilter, order=-90)
  ├── Request Logger   (GlobalFilter, order=-50)
  └── CORS             (Spring Cloud Gateway global config)
         │
  ┌──────┼──────────────────────────┐
  ▼      ▼                          ▼
AUTH  STUDENT                  ATTENDANCE    RESULT
:8081  :8082                   :8083         :8084
  │      │                       │               │
  │      └────── Feign ─────────►│ exists(id)    │
  │      └────── Feign ──────────────────────────►  exists(id)
  │
  All register with EUREKA :8761
  Gateway resolves lb://SERVICE-NAME dynamically
```

---

## 9. API Endpoints Summary

| Method | Path                              | Auth Required | Roles           |
|--------|-----------------------------------|---------------|-----------------|
| POST   | /api/auth/register                | No            | Public          |
| POST   | /api/auth/login                   | No            | Public          |
| POST   | /api/auth/refresh                 | No            | Public (token)  |
| GET    | /api/auth/validate                | No            | Public (token)  |
| GET    | /api/students                     | Yes           | ALL             |
| POST   | /api/students                     | Yes           | ADMIN           |
| GET    | /api/students/{id}                | Yes           | ALL             |
| PUT    | /api/students/{id}                | Yes           | ADMIN           |
| DELETE | /api/students/{id}                | Yes           | ADMIN           |
| GET    | /api/students/{id}/exists         | Internal      | Internal only   |
| GET    | /api/attendance                   | Yes           | ALL             |
| POST   | /api/attendance                   | Yes           | ADMIN, FACULTY  |
| GET    | /api/attendance/{id}              | Yes           | ALL             |
| PUT    | /api/attendance/{id}              | Yes           | ADMIN, FACULTY  |
| DELETE | /api/attendance/{id}              | Yes           | ADMIN           |
| GET    | /api/attendance/student/{id}      | Yes           | ALL             |
| GET    | /api/results                      | Yes           | ALL             |
| POST   | /api/results                      | Yes           | ADMIN, FACULTY  |
| GET    | /api/results/{id}                 | Yes           | ALL             |
| PUT    | /api/results/{id}                 | Yes           | ADMIN, FACULTY  |
| DELETE | /api/results/{id}                 | Yes           | ADMIN           |
| GET    | /api/results/student/{id}         | Yes           | ALL             |
| GET    | /api/results/student/{id}/summary | Yes           | ALL             |

---

## 10. Constraints and Assumptions

1. The system targets a single institution (single-tenant).
2. MySQL 8.x is the required database engine.
3. Java 17 (LTS) and Spring Boot 3.4.x are the mandated runtime versions.
4. The frontend is a single-page application served at `http://localhost:5173` in development.
5. The `JWT_SECRET` environment variable MUST be overridden in any production deployment.
6. Attendance and Result services do NOT have a direct database foreign key to the students
   table; referential integrity is enforced at the application layer via Feign.
7. All timestamps in the system use UTC.
8. Token expiry defaults to 24 hours and is configurable via `JWT_EXPIRATION_MS`.
