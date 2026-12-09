[![Task Manager CI](https://github.com/kaviyaelu20/15-day-tech-streak/actions/workflows/ci.yml/badge.svg)](https://github.com/kaviyaelu20/15-day-tech-streak/actions/workflows/ci.yml)

# Day 9 – Spring Boot with a Database

## Task Manager REST API

A database-connected REST API built using **Java and Spring Boot** to manage tasks. This project demonstrates CRUD operations, database integration, input validation, persistent data storage, and automated testing.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- JUnit 5
- Mockito
- MockMvc
- GitHub Actions

## Features

- Create a new task
- Retrieve all tasks
- Retrieve a task by ID
- Update an existing task
- Delete a task
- Validate task titles
- Store task data in an H2 database
- Preserve data after application restarts
- Automated service and controller tests
- Continuous Integration using GitHub Actions

## Database Configuration

This project uses an H2 file-based database.

Database URL:

`jdbc:h2:file:./data/tasksdb`

The file-based database preserves task records after the application is restarted.

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve a task by ID |
| POST | `/api/tasks` | Create a new task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Example JSON Request

```json
{
  "title": "Learn Spring Boot",
  "description": "Build a database-connected REST API",
  "completed": false
}
```

## Input Validation

The API uses:

- `@NotBlank` – Prevents empty task titles.
- `@Size(max = 100)` – Limits task titles to 100 characters.
- `@Valid` – Activates request validation.

Invalid task titles are rejected with HTTP 400 Bad Request.

## Testing

The project includes:

- JUnit 5 for unit testing.
- Mockito for mocking service dependencies.
- MockMvc for controller testing.

**Test results: 12 passed, 0 failures, 0 errors.**

## Continuous Integration

GitHub Actions automatically runs Maven tests whenever code is pushed to the `main` branch or a pull request is created.

Workflow file: `.github/workflows/ci.yml`

## How to Run

1. Clone the repository.
2. Open the project folder in the terminal.
3. Run:

```bash
mvn spring-boot:run
```

4. API base URL: `http://localhost:8080`

## Learning Outcomes

- Understanding Spring Boot application architecture.
- Building REST APIs using Spring Web.
- Implementing CRUD operations.
- Connecting Spring Boot with an H2 database.
- Using Spring Data JPA and Hibernate.
- Implementing input validation.
- Writing unit and controller tests.
- Automating tests using GitHub Actions.

---

**Day 9 – 15-Day Tech Streak**
