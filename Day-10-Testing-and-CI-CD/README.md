# Day 10 – Testing and CI/CD

## Task Manager API – Automated Testing and Continuous Integration

This project focuses on improving the Task Manager REST API through automated testing and Continuous Integration using GitHub Actions.

## Technologies Used

- Java 17
- Spring Boot
- JUnit 5
- Mockito
- MockMvc
- Maven
- GitHub Actions

## Testing

Implemented automated tests for the Task Manager application.

### Service Layer Testing
- Tested retrieving all tasks.
- Tested retrieving a task by ID.
- Tested creating a task.
- Tested updating an existing task.
- Tested deleting an existing task.
- Tested deleting a task that does not exist.

### Controller Layer Testing
- Tested retrieving all tasks.
- Tested retrieving a task by ID.
- Tested handling a task that does not exist.
- Tested creating a task.
- Tested deleting a task.

## Test Results

- Total tests: 12
- Passed: 12
- Failures: 0
- Errors: 0

**Build Status: SUCCESS**

## Continuous Integration

Configured GitHub Actions to automatically run Maven tests whenever code is pushed to the `main` branch or a pull request is created.

Workflow file: `.github/workflows/ci.yml`

## GitHub Actions

The CI pipeline completed successfully.

![Task Manager CI](https://github.com/kaviyaelu20/15-day-tech-streak/actions/workflows/ci.yml/badge.svg)

## Project Structure

```text
Day-10-Testing-and-CI-CD/
├── README.md
└── screenshots/
```

The test classes and application code are maintained in the Day 9 Task Manager API project.

## Learning Outcomes

- Understanding automated testing.
- Writing unit tests using JUnit 5.
- Mocking dependencies using Mockito.
- Testing REST controllers using MockMvc.
- Configuring GitHub Actions.
- Understanding Continuous Integration.

---

**Day 10 – 15-Day Tech Streak**
