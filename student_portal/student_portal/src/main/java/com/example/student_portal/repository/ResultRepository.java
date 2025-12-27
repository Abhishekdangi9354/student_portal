package com.example.student_portal.repository;

import com.example.student_portal.Entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {

    @Query("SELECT r FROM Result r WHERE r.student.id = :studentId")
    List<Result> findResultsByStudentId(Long studentId);
}

