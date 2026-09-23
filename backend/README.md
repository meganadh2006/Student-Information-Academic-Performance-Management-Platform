# School Management System Backend

Spring Boot microservices backend for the Northstar React frontend.

## Architecture

React communicates only with the API Gateway on `http://localhost:8080`. The gateway uses Eureka service discovery and Spring Cloud LoadBalancer to route to `AUTH-SERVICE`, `STUDENT-SERVICE`, `ATTENDANCE-SERVICE`, and `RESULT-SERVICE`. Attendance and Result use OpenFeign to call Student Service and never access its database.

## Services and ports

| Service | Port | Database |
|---|---:|---|
| Eureka Server | 8761 | none |
| API Gateway | 8080 | none |
| Auth Service | 8081 | student_edu_db |
| Student Service | 8082 | student_edu_db |
| Attendance Service | 8083 | student_edu_db |
| Result Service | 8084 | student_edu_db |

## Requirements

- Java 17+
Database credentials are configurable with `DB_USERNAME`, `DB_PASSWORD`, and `DB_URL`. The default local password is `root`; change it for your machine.

## Build

From the `backend` directory:

```bash
mvn clean package -DskipTests
```

## Start services

Open six terminals and run these commands in order:

```bash
mvn -pl eureka-server spring-boot:run
mvn -pl auth-service spring-boot:run
mvn -pl student-service spring-boot:run
mvn -pl attendance-service spring-boot:run
mvn -pl result-service spring-boot:run
mvn -pl api-gateway spring-boot:run
```

Eureka dashboard: `http://localhost:8761`
Frontend: `http://localhost:5173`

For another instance, override the port and use the same service name, for example:

```bash
mvn -pl student-service spring-boot:run -Dspring-boot.run.arguments="--server.port=8092"
```

## API

All frontend requests should use the gateway.

- `POST /api/auth/register` with `{ "username": "admin", "password": "admin123", "role": "ADMIN" }`
- `POST /api/auth/login` with `{ "username": "admin", "password": "admin123" }`
- `POST|GET /api/students`
- `GET|PUT|DELETE /api/students/{id}`
- `GET /api/students/{id}/exists`
- `POST|GET /api/attendance`
- `GET /api/attendance/student/{studentId}`
- `PUT|DELETE /api/attendance/{id}`
- `POST|GET /api/results`
- `GET /api/results/student/{studentId}`
- `GET /api/results/student/{studentId}/summary`
- `PUT|DELETE /api/results/{id}`

Use `Authorization: Bearer <token>` for all non-auth endpoints.

## JWT and security

Auth Service stores BCrypt hashes, never plaintext passwords, and returns a signed JWT. JWT secret and expiration are configurable using `JWT_SECRET` and `JWT_EXPIRATION_MS`. Register a user before the first login; there is no hardcoded user account.

## Postman flow

1. Register through `http://localhost:8080/api/auth/register`.
2. Login through `http://localhost:8080/api/auth/login`.
3. Copy `token` from the response.
4. Set Bearer Token on protected requests.
5. Create a student before creating attendance or results.

## Troubleshooting

- `ERR_CONNECTION_REFUSED` on port 8080: start Eureka, Auth Service, and Gateway.
- Auth Service fails on startup: check MySQL is running and `DB_USERNAME` / `DB_PASSWORD` are correct.
- Gateway returns 503: confirm the target service is registered in Eureka.
- Frontend CORS errors: keep the frontend at `http://localhost:5173` or update the gateway CORS origin.

## View records in MySQL

Connect to MySQL with MySQL Workbench using `localhost:3306`, user `root`, and your configured password. All services use the shared `student_edu_db` database.

```sql
USE student_edu_db;
SELECT id, username, role FROM users;

SELECT student_id, name, class, section FROM students;

SELECT attendance_id, student_id, date, status FROM attendance ORDER BY date DESC;

SELECT result_id, student_id, subject, marks FROM results;
```

To view all record counts at once:

```sql
SELECT 'users' AS table_name, COUNT(*) AS records FROM student_edu_db.users
UNION ALL SELECT 'students', COUNT(*) FROM student_edu_db.students
UNION ALL SELECT 'attendance', COUNT(*) FROM student_edu_db.attendance
UNION ALL SELECT 'results', COUNT(*) FROM student_edu_db.results;
```
- Login returns 401: register the account first and use the same username/password.
