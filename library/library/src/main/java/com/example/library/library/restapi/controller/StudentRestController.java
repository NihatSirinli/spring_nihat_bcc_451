package com.example.library.library.restapi.controller;

import com.example.library.library.restapi.model.dto.StudentDTO;
import com.example.library.library.restapi.service.StudentService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@Data
@RestController
public class StudentRestController {

    private final StudentService service;

    @GetMapping("/students")
    public String getStudents() {
        return "List of students";
    }

    @GetMapping("/students")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        StudentDTO model = service.getStudentById(id);

        return ResponseEntity.ok(model);
    }

    @PostMapping("/students")
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO model) {
        StudentDTO create = service.createStudent(model);

        return ResponseEntity.ok(model);
    }

    @PutMapping("/students/{id}")
    public String updateStudent(@PathVariable Long id) {
        return "Student found & updated!";
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable Long id) {
        return "Student found & deleted!";
    }
}
