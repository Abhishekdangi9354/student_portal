package com.example.student_portal.controller;


import com.example.student_portal.Entity.Result;
import com.example.student_portal.Entity.Student;
import com.example.student_portal.repository.ResultRepository;
import com.example.student_portal.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private ResultRepository resultRepository;

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @GetMapping
    public Page<Student> getStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy) {

        return studentService.getAllStudents(page, size, sortBy);
    }

    @GetMapping("/{studentId}/results")
    public List<Result> getStudentResults(@PathVariable Long studentId) {
        return resultRepository.findResultsByStudentId(studentId);
    }
}
