package com.Anton.Student.controllers;

import com.Anton.Student.services.StudentService;
import com.Anton.Student.models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping
    public List<Student> getAllStudents(){
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id){
            Student ans = service.getStudentById(id);
            return new ResponseEntity<>(ans,HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<String> addStudent(@RequestBody Student student){
            service.addStudent(student);
            return new ResponseEntity<>("Added: " + student.toString(),HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student , @PathVariable int id){
            Student ans = service.updateStudentById(student,id);
            return new ResponseEntity<>(ans,HttpStatus.OK);
    }

    @PutMapping()
    public ResponseEntity<Student> updateStudent(@RequestBody Student student){
            Student ans = service.updateStudent(student);
            return new ResponseEntity<>(ans, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id){
            service.deleteStudent(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
    }

}
