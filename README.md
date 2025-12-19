# MiniSchedule

Small REST service for scheduling appointments with conflict validation, built with Spring Boot, JPA, Flyway, and PostgreSQL.

## Stack
- Java 17 + Spring Boot 4 (Web MVC, Data JPA, Validation)
- Flyway for migrations
- PostgreSQL
- Lombok

## Prerequisites
- Java 17+
- PostgreSQL running and accessible at `localhost:5432`
  - Database: `minisched`
  - User: `minisched_user`
  - Password: `minisched_pass`
  - (configurable in `src/main/resources/application.properties`)

## Run locally
```bash
# apply migrations and start the API
./mvnw spring-boot:run
```

Optional: only run migrations
```bash
./mvnw -DskipTests flyway:migrate
```

## Main endpoints
- `POST /api/schedules` — create a schedule.
- `PUT /api/schedules/{id}` — update title/description/period.
- `PUT /api/schedules/{id}/cancel` — cancel a schedule.
- `PUT /api/schedules/{id}/complete` — mark as completed.
- `GET /api/schedules/{id}` — fetch by id.

### Sample payload
```json
{
  "title": "Team meeting",
  "description": "Sprint planning",
  "fromDate": "2025-01-10T14:00:00",
  "toDate": "2025-01-10T15:00:00",
  "user": "alice"
}
```

Time ranges are validated (`fromDate < toDate`) and cannot conflict for the same `user` against existing intervals.

## Useful scripts
- Run tests (if present): `./mvnw test`
- Clean build: `./mvnw clean`

## License
Educational/demo project. Adjust as needed.
