
# Day 11 – Docker and Cloud Deployment

## Objective
Learn Docker fundamentals, containerize a Spring Boot REST API, manage the application using Docker Compose, and deploy it to the cloud using Render.

## Project Overview
This project uses the Task Manager REST API developed on Day 9.

The Spring Boot application is packaged into a Docker image and run inside a container. Docker Compose manages the local application, while a named Docker volume preserves H2 database data.

The application is also deployed to Render using Docker and is accessible through a public URL.

## Technologies Used
- Java 17
- Spring Boot
- Maven
- Docker
- Docker Compose
- H2 Database
- REST API
- Render (Cloud Deployment)

## Project Structure
```text
Day-11-Docker-and-Cloud-Deployment/
├── Dockerfile
├── docker-compose.yml
├── README.md
└── screenshots/
    ├── docker-build.png
    ├── container-running.png
    └── database-persistence.png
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

The application was stopped and recreated using Docker Compose. The previously created task was still available after restarting the container, verifying database persistence locally.

## Cloud Deployment

The Task Manager API was successfully deployed to **Render** using Docker.

### Live Application
**Application URL:**

https://task-manager-api-3wkk.onrender.com

**REST API Endpoint:**

https://task-manager-api-3wkk.onrender.com/api/tasks

### Cloud Deployment Configuration
- Platform: Render
- Deployment method: Docker
- Runtime: Java 17
- Application framework: Spring Boot
- Container port: 10000
- Maven dependency resolution: Google Asia Pacific Maven Central mirror

### Deployment Verification
- Docker image built successfully on Render.
- Spring Boot application started successfully.
- Tomcat started on port 10000.
- Render confirmed that the service was live.
- Public REST API endpoint tested successfully.

**Note:** Render's free instance may spin down after inactivity. The H2 file-based database uses temporary filesystem storage, so data may not persist across restarts or redeployments.

## Test Results
- Docker image built successfully.
- Container started successfully.
- GET request tested successfully.
- POST request tested successfully.
- Task retrieved successfully.
- Database persistence verified after local container recreation.
- Cloud deployment completed successfully.
- Live REST API endpoint tested successfully.

## Learning Outcomes
- Understood Docker images and containers.
- Created a multi-stage Dockerfile.
- Used Docker Compose to manage an application.
- Learned about Docker named volumes.
- Verified REST API functionality inside a container.
- Tested database persistence across container recreation.
- Learned how to deploy a Dockerized Spring Boot application to the cloud.
- Successfully deployed and tested a live REST API using Render.

## Project Status

- [x] Spring Boot application containerized using Docker.
- [x] Docker image built successfully.
- [x] Docker Compose configuration created and tested.
- [x] REST API tested inside the Docker container.
- [x] Database persistence verified using Docker volumes.
- [x] Screenshots and documentation added to GitHub.
- [x] Application deployed successfully to Render.
- [x] Live cloud API endpoint tested successfully.

## Screenshots

### 1. Docker Image Build
![Docker Build](screenshots/docker-build.png)

### 2. Running Docker Container
![Container Running](screenshots/container-running.png)

### 3. Database Persistence Test
![Database Persistence](screenshots/database-persistence.png)
