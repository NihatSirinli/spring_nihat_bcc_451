package com.example.library.library.restapi.repository;

import com.example.library.library.restapi.model.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Repository
    public class StudentRepository {
        private final Map<Long, Student> database = new HashMap<>();
        private long idCounter = 1; // счетчик

        public Student save(Student student) {
            if (student.getId() == null) {
                student.setId(idCounter++);
            }

            database.put(student.getId(), student);
            return student;
        }

        // get student by id
        public Optional<Student> findById(Long Id) {
            return Optional.ofNullable(database.get(id));
        }
    }
