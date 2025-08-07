package com.microservice.student.service;

import com.microservice.student.entities.Student;
import com.microservice.student.persistence.IStudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements IStudentService{

    private IStudentRepository iStudentRepository;

    @Override
    public List<Student> findAllStudents() {
        return (List<Student>) iStudentRepository.findAll();
    }

    @Override
    public Optional<Student> findStudentById(Long idStudent) {
        return iStudentRepository.findById(idStudent);
    }

    @Override
    public Student saveNewStudent(Student student) {
        return iStudentRepository.save(student);
    }

    @Override
    public List<Student> findAllStudentsByIdCourse(Long idCourse) {
        return iStudentRepository.findAllStudentsByIdCourse(idCourse);
    }
}
