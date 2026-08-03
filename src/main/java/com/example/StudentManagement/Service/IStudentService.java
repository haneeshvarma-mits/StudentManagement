package com.example.StudentManagement.Service;

import com.example.StudentManagement.Entity.Student;

import java.util.List;

public interface IStudentService {

    Student createStudent(Student student);

    List<Student> getAllStudents();

    Student loginStudent(String name, String rollNumber);

    Student getStudentById(Long id);

    Student deleteStudentById(Long id);
}
