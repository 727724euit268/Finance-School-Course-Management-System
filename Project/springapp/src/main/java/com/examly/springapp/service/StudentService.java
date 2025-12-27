package com.examly.springapp.service;

import com.examly.springapp.model.Student;
import java.util.List;

public interface StudentService {
    Student addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    Student getStudentByEmail(String email);
}