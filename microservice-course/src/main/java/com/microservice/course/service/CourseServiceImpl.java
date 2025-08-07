package com.microservice.course.service;

import com.microservice.course.entities.Course;
import com.microservice.course.persistence.ICourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements ICourseService{

    private ICourseRepository iCourseRepository;

    @Override
    public List<Course> findAllCourses() {
        return (List<Course>) iCourseRepository.findAll();
    }

    @Override
    public Optional<Course> findCourseById(Long idCourse) {
        return iCourseRepository.findById(idCourse);
    }

    @Override
    public Course saveNewCourse(Course course) {
        return iCourseRepository.save(course);
    }
}
