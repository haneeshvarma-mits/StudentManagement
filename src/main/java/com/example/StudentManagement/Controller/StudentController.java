package com.example.StudentManagement.Controller;

import com.example.StudentManagement.Entity.Student;
import com.example.StudentManagement.Service.imp.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/student")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public ResponseEntity<?> createStudent(@RequestBody Student student){
        HashMap<String,Object> response = new HashMap<>();
        try{
            Student student1 = studentService.createStudent(student);
            response.put("status",true);
            response.put("student",student1);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            response.put("status",false);
            response.put("message",e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }

    }

    @PostMapping("/login")
    public ResponseEntity<?> studentLogin(@RequestParam String name, @RequestParam String rollNumber){
        HashMap<String,Object> response = new HashMap<>();
        try{
            Student student1 = studentService.loginStudent(name,rollNumber);
            response.put("status",true);
            response.put("student",student1);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            response.put("status",false);
            response.put("message",e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/allStudents")
    public ResponseEntity<?> getALLStudents(){
        HashMap<String,Object> response = new HashMap<>();
        try{
            List<Student> student1 = studentService.getAllStudents();
            response.put("status",true);
            response.put("student",student1);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            response.put("status",false);
            response.put("message",e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id){
        HashMap<String,Object> response = new HashMap<>();
        try{
            Student student1 = studentService.getStudentById(id);
            response.put("status",true);
            response.put("student",student1);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            response.put("status",false);
            response.put("message",e.getMessage());
            return ResponseEntity.status(404).body(response);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id){
        HashMap<String,Object> response = new HashMap<>();
        try{
            Student student1 = studentService.deleteStudentById(id);
            response.put("status",true);
            response.put("student",student1);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            response.put("status",false);
            response.put("message",e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
