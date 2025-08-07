package com.microservice.student.service;

import com.microservice.student.entities.Student;

import java.util.List;
import java.util.Optional;

public interface IStudentService {
    List<Student> findAllStudents();
    Optional<Student> findStudentById(Long idStudent);
    Student saveNewStudent(Student student);
    List<Student> findAllStudentsByIdCourse(Long idCourse);
}
