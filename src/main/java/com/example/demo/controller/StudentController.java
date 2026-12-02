package com.example.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ==========================================
    // 1. GIAO DIỆN WEB (Render Thymeleaf HTML)
    // ==========================================
    
    // Khi truy cập http://localhost:8080/ hoặc http://localhost:8080/students
    @GetMapping({"/", "/students", "/student.html"})
    public String index() {
        // Trả về file students.html trong thư mục templates
        return "students"; 
    }

    // ==========================================
    // 2. RESTful APIs (Trả về JSON dữ liệu)
    // ==========================================

    @GetMapping("/api/students")
    @ResponseBody
    public List<Student> listStudents(@RequestParam(required = false) String keyword) {
        return studentService.search(keyword);
    }

    @GetMapping("/api/students/{id}")
    @ResponseBody
    public Student getStudent(@PathVariable UUID id) {
        return studentService.getById(id);
    }

    @PostMapping("/api/students")
    @ResponseBody
    public Student createStudent(@RequestBody Student student) {
        return studentService.save(student);
    }

    @PutMapping("/api/students/{id}")
    @ResponseBody
    public Student updateStudent(
            @PathVariable UUID id,
            @RequestBody Student student) {
        student.setId(id);
        return studentService.save(student);
    }

    @DeleteMapping("/api/students/{id}")
    @ResponseBody
    public void deleteStudent(@PathVariable UUID id) {
        studentService.delete(id);
    }
}