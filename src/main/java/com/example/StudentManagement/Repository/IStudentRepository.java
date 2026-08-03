package com.example.StudentManagement.Repository;

import com.example.StudentManagement.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IStudentRepository extends JpaRepository<Student,Long> {

    Optional<Student> findByNameAndRollNumber(String name, String rollNumber);
}
