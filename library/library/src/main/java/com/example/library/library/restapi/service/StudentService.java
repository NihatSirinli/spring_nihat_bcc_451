package com.example.library.library.restapi.service;

import com.example.library.library.restapi.model.dto.StudentDTO;
import com.example.library.library.restapi.model.entity.Student;
import com.example.library.library.restapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentDTO getStudentById(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        StudentDTO model = new StudentDTO();
        model.setName(student.getName());
        model.setName(student.getName());
        model.setAge(student.getAge());
        model.setEmail(student.getEmail());
        model.setAddress(student.getAddress());
        return model;
    }

    public StudentDTO createStudent(StudentDTO model){
        Student student = new Student();
        student.setName(student.getName());
        student.setName(student.getName());
        student.setAge(student.getAge());
        student.setEmail(student.getEmail());
        student.setAddress(student.getAddress());

        Student savedStudent = repository.save(student);
        model.setId(savedStudent.getId());
        return model;
    }
}
