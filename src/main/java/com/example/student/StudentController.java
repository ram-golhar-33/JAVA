package com.example.student;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    // Existing service endpoint
    @GetMapping(value = "/student", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getStudentLegacy() {
        return "Student microservice is running";
    }

    // Application status
    @GetMapping("/api/v1/students/status")
    public StudentStatus getStudentStatus() {
        return new StudentStatus("UP", Instant.now());
    }

    // Get all students
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return List.copyOf(students.values());
    }

    // Get student by ID
    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.of(Optional.ofNullable(students.get(id)));
    }

    // Add student
    @PostMapping("/students")
    @ResponseStatus(HttpStatus.CREATED)
    public Student addStudent(@RequestBody StudentRequest request) {
        Long id = idGenerator.incrementAndGet();

        Student student = new Student(
                id,
                request.name(),
                request.email(),
                request.course()
        );

        students.put(id, student);
        return student;
    }

    // Update student
    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentRequest request) {

        if (!students.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }

        Student updatedStudent = new Student(
                id,
                request.name(),
                request.email(),
                request.course()
        );

        students.put(id, updatedStudent);
        return ResponseEntity.ok(updatedStudent);
    }

    // Delete student
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        Student removed = students.remove(id);

        if (removed == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    public record Student(
            Long id,
            String name,
            String email,
            String course
    ) {}

    public record StudentRequest(
            String name,
            String email,
            String course
    ) {}

    public record StudentStatus(
            String status,
            Instant timestamp
    ) {}
}
