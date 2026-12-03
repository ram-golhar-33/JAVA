# Student Microservice

A RESTful Student Management Microservice developed using Java 21 and Spring Boot 3.

## Technologies Used

- Java 21
- Spring Boot 3.5.6
- Maven
- Spring Boot Web
- Spring Boot Validation
- Spring Boot Actuator
- SpringDoc OpenAPI / Swagger
- JUnit 5
- Mockito
- Git and GitLab

## Project Features

- Create student records
- Retrieve all students
- Retrieve a student by ID
- Update student information
- Delete student records
- Validate student input
- Monitor application health
- Interactive API documentation using Swagger

## Project Structure

```text
student-microservice/
├── src/
│   ├── main/
│   │   ├── java/com/example/student/
│   │   │   ├── StudentApplication.java
│   │   │   └── StudentController.java
│   │   └── resources/
│   └── test/
├── pom.xml
├── Dockerfile
└── README.md
```

## Run the Application

Requirements: Java 21 and Maven.

Build:

```bash
mvn clean package
```

Run:

```bash
java -jar target/student-microservice-1.3.0.jar
```

Application URL:

```text
http://localhost:8081
```

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /students | Get all students |
| GET | /students/{id} | Get student by ID |
| POST | /students | Create student |
| PUT | /students/{id} | Update student |
| DELETE | /students/{id} | Delete student |
| GET | /api/v1/students/status | Check application status |

## Swagger Documentation

```text
http://localhost:8081/swagger-ui/index.html
```

## Health Check

```text
http://localhost:8081/actuator/health
```

## Developer

Ramkrushna Golhar

Java | Spring Boot | AWS | Cloud & DevOps