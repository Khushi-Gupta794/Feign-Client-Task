package com.example.sms.Controller;

import com.example.sms.Entity.Courses;
import com.example.sms.Entity.Enrollment;
import com.example.sms.Entity.Teacher;
import com.example.sms.Service.MainService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MainController {

    private final MainService service;

    public MainController(MainService service) {
        this.service = service;
    }

    // ================= TEACHER =================

    @PostMapping("/teachers")
    public Teacher createTeacher(@RequestBody Teacher teacher) {
        return service.createTeacher(teacher);
    }

    @GetMapping("/teachers")
    public List<Teacher> getAllTeachers() {
        return service.getAllTeachers();
    }

    @DeleteMapping("/teachers/{id}")
    public void deleteTeacher(@PathVariable Long id) {
        service.deleteTeacher(id);
    }

    @GetMapping("/teachers/paging")
    public Page<Teacher> getTeachers(
            @RequestParam int page,
            @RequestParam int size) {
        return service.getTeachers(page, size);
    }

    // ================= COURSE =================

    @PostMapping("/courses")
    public Courses createCourse(@RequestBody Courses course) {
        return service.createCourse(course);
    }

    @GetMapping("/courses")
    public List<Courses> getAllCourses() {
        return service.getAllCourses();
    }

    @DeleteMapping("/courses/{id}")
    public void deleteCourse(@PathVariable Long id) {
        service.deleteCourse(id);
    }

    // ================= ENROLLMENT =================

    @PostMapping("/enroll")
    public Enrollment enrollStudent(
            @RequestParam Long studentId,
            @RequestParam Long courseId,
            @RequestParam String grade) {

        return service.enrollStudent(studentId, courseId, grade);
    }

    @GetMapping("/enroll")
    public List<Enrollment> getAllEnrollments() {
        return service.getAllEnrollments();
    }
}