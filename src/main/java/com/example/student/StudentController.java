package com.example.student;

import java.time.Instant;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping(value = "/student", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getStudentLegacy() {
        return "Student microservice is running";
    }

    @GetMapping(value = "/api/v1/students/status", produces = MediaType.APPLICATION_JSON_VALUE)
    public StudentStatus getStudentStatus() {
        return new StudentStatus("UP", Instant.now());
    }

    public record StudentStatus(String status, Instant timestamp) {
    }
}