package com.example.library.restapi.service;

import com.example.library.restapi.exceptions.NotFoundException;
import com.example.library.restapi.model.entity.Student;
import com.example.library.restapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found with id: " + id));
    }

    public Student create(Student student) {
        return repository.save(student);
    }

    public Student update(Long id, Student newStudent) {
        Student student1 = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found with id: " + id));

        student1.setName(newStudent.getName()); // name:oMAR -> newName: -> Omar
        student1.setAge(newStudent.getAge()); // name:oMAR -> newName: -> Omar
        student1.setEmail(newStudent.getEmail()); // name:oMAR -> newName: -> Omar

        return repository.save(student1);
    }

}
