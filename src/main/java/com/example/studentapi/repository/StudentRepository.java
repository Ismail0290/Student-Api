package com.example.studentapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentapi.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByBranch(String branch);

}