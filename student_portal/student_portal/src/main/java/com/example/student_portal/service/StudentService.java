package com.example.student_portal.service;
import com.example.student_portal.Entity.Student;
import org.springframework.data.domain.Page;

public interface StudentService {

    Student saveStudent(Student student);

    Page<Student> getAllStudents(int page, int size, String sortBy);
}

