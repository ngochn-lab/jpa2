package com.cybersoft.jpap2.service;

import com.cybersoft.jpap2.entity.Course;
import com.cybersoft.jpap2.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourse() {
        return courseRepository.findAll();
    }

    public Boolean addCourse(Course course) {
        Course course1 = courseRepository.save(course);
        return true;
    }
}
