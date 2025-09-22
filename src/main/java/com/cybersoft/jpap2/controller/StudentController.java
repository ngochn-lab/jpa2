package com.cybersoft.jpap2.controller;

import com.cybersoft.jpap2.entity.Student;
import com.cybersoft.jpap2.repository.StudentRepository;
import com.cybersoft.jpap2.request.AddStudentRequest;
import com.cybersoft.jpap2.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<?> getAllStudent() {
        return ResponseEntity.ok(studentService.getAllStudent());
    }

    @PostMapping
    public ResponseEntity<?> addStudent(@RequestBody AddStudentRequest addStudentRequest) {
        Student student = new Student();
        student.setName(addStudentRequest.getName());
        student.setEmail(addStudentRequest.getEmail());
        return ResponseEntity.ok(studentService.addStudent(student));
    }

    @PostMapping("/{id}/courses/{courseId}")
    public ResponseEntity<?> addCourseToStudent(@PathVariable int id, @PathVariable int courseId) {
        return ResponseEntity.ok(studentService.addCourseToStudent(id, courseId));
    }

    @GetMapping("/{id}/courses")
    public ResponseEntity<?> getCoursesByStudentId(@PathVariable int id) {
        return ResponseEntity.ok(studentService.getCoursesByStudentId(id));
    }
}
