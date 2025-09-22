package com.cybersoft.jpap2.service;

import com.cybersoft.jpap2.entity.Course;
import com.cybersoft.jpap2.entity.Student;
import com.cybersoft.jpap2.repository.CourseRepository;
import com.cybersoft.jpap2.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public Boolean addStudent(Student student) {
        Student student1 = studentRepository.save(student);
        return true;
    }

    public Boolean addCourseToStudent(int id, int courseId) {
        Student student = studentRepository.findById(id).get();
        Course course = courseRepository.findById(courseId).get();
        student.getCourses().add(course);
        course.getStudents().add(student);
        studentRepository.save(student);
        courseRepository.save(course);
        return true;
    }

    public List<Course> getCoursesByStudentId(int id) {
        Student student = studentRepository.findById(id).get();
        return student.getCourses();
    }
}
