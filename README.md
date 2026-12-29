# Task Vault

A personalized Spring Boot task-management REST API.

**Student:** Shaik Sohael  
**Registration Number:** AP23110020003

## Technology

- Java 17
- Spring Boot 4.2.1
- Spring Data JPA
- Bean Validation
- H2 in-memory database
- Maven

## API

- `GET /api/tasks` - list tasks
- `GET /api/tasks?completed=false` - filter incomplete tasks
- `GET /api/tasks?priority=HIGH` - filter by priority
- `GET /api/tasks/{id}` - get one task
- `POST /api/tasks` - create a task
- `PUT /api/tasks/{id}` - replace a task
- `DELETE /api/tasks/{id}` - delete a task

Example:

```json
{
  "title": "Complete Java assignment",
  "description": "Review collections and streams",
  "priority": "HIGH",
  "dueDate": "2026-12-31",
  "completed": false
}
```

## Run

```bash
./mvnw spring-boot:run
```

H2 console: `http://localhost:8080/h2-console`
