# Day 9 – Spring Boot with a Database

## Task Manager REST API

A database-connected REST API built using **Java and Spring Boot** to manage tasks. This project demonstrates CRUD operations, database integration, input validation, and persistent data storage.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven

## Features

- Create a new task
- Retrieve all tasks
- Retrieve a task by ID
- Update an existing task
- Delete a task
- Validate task titles
- Store task data in an H2 database
- Preserve data even after application restarts

## Database Configuration

This project uses an H2 file-based database.

Database URL:

`jdbc:h2:file:./data/tasksdb`

Unlike an in-memory database, the file-based database preserves task records after the application is restarted.

The H2 Console is enabled for database inspection.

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

The API includes validation using:

- `@NotBlank` – Prevents empty task titles.
- `@Size(max = 100)` – Limits task titles to 100 characters.
- `@Valid` – Activates request validation.

Invalid task titles are rejected with HTTP 400 Bad Request.

## How to Run

1. Clone the repository.
2. Open the project folder in the terminal.
3. Run the application:

```bash
mvn spring-boot:run
```

4. The API will be available at:

`http://localhost:8080`

## Project Structure

```text
task-manager-api/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/taskmanager/
│   │   │   ├── model/
│   │   │   │   └── Task.java
│   │   │   ├── TaskController.java
│   │   │   ├── TaskRepository.java
│   │   │   ├── TaskService.java
│   │   │   ├── HelloController.java
│   │   │   └── TaskmanagerApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/example/taskmanager/
│           └── TaskmanagerApplicationTests.java
│
├── .gitignore
├── pom.xml
└── README.md
```

## Learning Outcomes

- Understanding Spring Boot application architecture.
- Building REST APIs using Spring Web.
- Implementing CRUD operations.
- Connecting Spring Boot with an H2 database.
- Using Spring Data JPA and Hibernate.
- Implementing input validation.
- Understanding persistent database storage.

---

**Day 9 – 15-Day Tech Streak**
