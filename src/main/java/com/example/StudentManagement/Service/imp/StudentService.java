package com.example.StudentManagement.Service.imp;

import com.example.StudentManagement.Entity.Student;
import com.example.StudentManagement.Repository.IStudentRepository;
import com.example.StudentManagement.Service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService implements IStudentService {
    private final IStudentRepository studentRepository;


    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student loginStudent(String name, String rollNumber) {
        return studentRepository
                .findByNameAndRollNumber(name, rollNumber)
                .orElseThrow(() -> new RuntimeException("Invalid name or roll number"));
    }

    @Override
    public Student getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id not found"));
        return student;
    }

    @Override
    public Student deleteStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("id not found"));
        studentRepository.delete(student);
        return student;
    }
}
