# Task Manager REST API

A beginner-friendly REST API built using **Java and Spring Boot** to manage tasks. This project demonstrates the four basic CRUD operations.

## Technologies Used
- Java
- Spring Boot
- Spring Web
- Maven

## Features
- Create a new task
- View all tasks
- Update an existing task
- Delete a task

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Retrieve all tasks |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## How to Run

1. Open the project folder in the terminal.
2. Run the application:

```bash
mvn spring-boot:run
```

3. The API will run at:

`http://localhost:8080`

## Example Task

```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "description": "Build my first REST API",
  "completed": false
}
```

## Note
This project currently uses in-memory storage. Tasks are cleared when the application restarts.

---

**Day 8 – 15-Day Tech Streak**