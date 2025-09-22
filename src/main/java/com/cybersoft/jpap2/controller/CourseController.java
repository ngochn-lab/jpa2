package com.cybersoft.jpap2.controller;

import com.cybersoft.jpap2.entity.Course;
import com.cybersoft.jpap2.request.AddCourseRequest;
import com.cybersoft.jpap2.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<?> getAllCourse() {
        return ResponseEntity.ok(courseService.getAllCourse());
    }

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody AddCourseRequest request) {
        Course course = new Course();
        course.setTitle(request.getTitle());
        return ResponseEntity.ok(courseService.addCourse(course));
    }
}
