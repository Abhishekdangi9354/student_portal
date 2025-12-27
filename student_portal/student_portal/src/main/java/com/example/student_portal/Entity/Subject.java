package com.example.student_portal.Entity;

import jakarta.persistence.*;
import lombok.Data;

    @Entity
    @Data
    public class Subject {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String subjectName;
    }


