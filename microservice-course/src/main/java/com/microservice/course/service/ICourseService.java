package com.microservice.course.service;

import com.microservice.course.entities.Course;

import java.util.List;
import java.util.Optional;

public interface ICourseService {
    List<Course> findAllCourses();
    Optional<Course> findCourseById(Long idCourse);
    Course saveNewCourse(Course course);
}
