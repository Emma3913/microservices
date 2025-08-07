package com.microservice.course.controller;

import com.microservice.course.entities.Course;
import com.microservice.course.service.CourseServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/course")
@RequiredArgsConstructor
public class CourseController {

    private CourseServiceImpl courseServiceImpl;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Course saveNewStudent(@RequestBody Course course) {
        return courseServiceImpl.saveNewCourse(course);
    }

    @GetMapping("/all-courses")
    public ResponseEntity<?> findAllStudents() {
        return ResponseEntity.of(Optional.ofNullable(courseServiceImpl.findAllCourses()));
    }

    @GetMapping("/search/{idCourse}")
    public ResponseEntity<?> fidndtudentById(@PathVariable Long idCourse){
        return ResponseEntity.of(courseServiceImpl.findCourseById(idCourse));
    }
}
