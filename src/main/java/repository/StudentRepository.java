package com.example.ucs067.student_management.repository;

import com.example.ucs067.student_management.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}


