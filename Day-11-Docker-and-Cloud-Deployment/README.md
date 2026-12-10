
# Day 11 – Docker and Cloud Deployment

## Objective
Learn Docker fundamentals, containerize a Spring Boot REST API, and manage the application using Docker Compose.

## Project Overview
This project uses the Task Manager REST API developed on Day 9.

The Spring Boot application is packaged into a Docker image and run inside a container. Docker Compose manages the application, while a named Docker volume preserves H2 database data.

## Technologies Used
- Java 17
- Spring Boot
- Maven
- Docker
- Docker Compose
- H2 Database
- REST API

## Project Structure
```text
Day-11-Docker-and-Cloud-Deployment/
├── Dockerfile
├── docker-compose.yml
├── README.md
└── screenshots/
```

## Dockerfile
The Dockerfile uses a multi-stage build:
1. Maven builds the Spring Boot application.
2. A lightweight Java runtime image runs the generated JAR file.

## Docker Compose
The `docker-compose.yml` file:
- Builds the Task Manager API.
- Maps port 8080.
- Creates a named volume called `task-data`.
- Uses `unless-stopped` as the restart policy.

## Commands Used

### Build Docker Image
```bash
docker build -t task-api -f Day-11-Docker-and-Cloud-Deployment/Dockerfile Day-9-Spring-Boot-with-a-Database/task-manager-api
```

### Start Application
```bash
docker compose -f Day-11-Docker-and-Cloud-Deployment/docker-compose.yml up --build -d
```

### Check Running Containers
```bash
docker compose -f Day-11-Docker-and-Cloud-Deployment/docker-compose.yml ps
```

### Test GET Request
```bash
curl http://localhost:8080/api/tasks
```

### Test POST Request
```bash
curl -X POST http://localhost:8080/api/tasks \
-H "Content-Type: application/json" \
-d '{"title":"Docker Compose Test","description":"Testing container and database"}'
```

### Stop Containers
```bash
docker compose -f Day-11-Docker-and-Cloud-Deployment/docker-compose.yml down
```

## Database Persistence
A named Docker volume (`task-data`) is mounted at `/app/data`.

The application was stopped and recreated using Docker Compose. The previously created task was still available after restarting the container, verifying database persistence.

## Test Results
- Docker image built successfully.
- Container started successfully.
- GET request tested successfully.
- POST request tested successfully.
- Task retrieved successfully.
- Database persistence verified after container recreation.

## Learning Outcomes
- Understood Docker images and containers.
- Created a multi-stage Dockerfile.
- Used Docker Compose to manage an application.
- Learned about Docker named volumes.
- Verified REST API functionality inside a container.
- Tested database persistence across container recreation.

## Status
Docker containerization and Docker Compose testing completed successfully.

Cloud deployment is the next step.

## Screenshots

### 1. Docker Image Build
![Docker Build](screenshots/docker-build.png)

### 2. Running Docker Container
![Container Running](screenshots/container-running.png)

### 3. Database Persistence Test
![Database Persistence](screenshots/database-persistence.png)

## Project Status

- [x] Spring Boot application containerized using Docker.
- [x] Docker image built successfully.
- [x] Docker Compose configuration created and tested.
- [x] REST API tested inside the Docker container.
- [x] Database persistence verified using Docker volumes.
- [x] Screenshots and documentation added to GitHub.
- [ ] Cloud deployment – planned as a future enhancement.

**Note:** The application currently runs locally using Docker and Docker Compose. Cloud deployment has not yet been performed.