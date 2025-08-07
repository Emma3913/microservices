package com.microservice.student.controller;

import com.microservice.student.entities.Student;
import com.microservice.student.service.StudentServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private StudentServiceImpl studentServiceImpl;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Student saveNewStudent(@RequestBody Student student) {
        return studentServiceImpl.saveNewStudent(student);
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAllStudents() {
        return ResponseEntity.of(Optional.ofNullable(studentServiceImpl.findAllStudents()));
    }

    @GetMapping("/search/{idStudent}")
    public ResponseEntity<?> fidndtudentById(@PathVariable Long idStudent){
        return ResponseEntity.of(studentServiceImpl.findStudentById(idStudent));

    }
}
