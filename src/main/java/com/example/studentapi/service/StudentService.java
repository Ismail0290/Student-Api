package com.example.studentapi.service;

import java.util.List;

import com.example.studentapi.entity.Student;

public interface StudentService {

    Student saveStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    void deleteStudent(Long id);

    List<Student> getStudentsByBranch(String branch);
}