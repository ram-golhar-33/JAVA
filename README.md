# Student Microservice

A Spring Boot 3 microservice that exposes student service status and standard operational health endpoints.

## Technology

- Java 21
- Spring Boot 3.5
- Spring Web
- Spring Actuator
- Springdoc OpenAPI
- Maven
- Docker
- GitHub Actions

## Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/student` | Legacy plain-text service check |
| `GET` | `/api/v1/students/status` | JSON service status |
| `GET` | `/actuator/health` | Application health and readiness |
| `GET` | `/actuator/health/liveness` | Kubernetes liveness probe |
| `GET` | `/actuator/health/readiness` | Kubernetes readiness probe |
| `GET` | `/swagger-ui` | Interactive API documentation |

## Run locally

Requirements: Java 21 and Maven 3.9+.

```powershell
mvn spring-boot:run
```

The default port is `8081`. Override it with `PORT`:

```powershell
$env:PORT="9090"
mvn spring-boot:run
```

## Build and test

```powershell
mvn clean verify
java -jar target/student-microservice-1.3.0.jar
```

## Docker

```powershell
docker build -t student-microservice:local .
docker run --rm -p 8081:8081 student-microservice:local
```

The image uses a multi-stage build and runs as a non-root user.

## CI/CD

GitHub Actions runs Maven tests for pushes and pull requests. Docker images are built for every run and published to Docker Hub only for changes merged to `main`.
