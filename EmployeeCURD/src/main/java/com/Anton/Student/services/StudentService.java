package com.Anton.Student.services;

import com.Anton.Student.exception.ResourceNotFoundException;
import com.Anton.Student.models.Student;
import com.Anton.Student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository repository;

    public List<Student> getAllStudents(){
        return  repository.findAll();
    }

    public Student getStudentById(int id){
        return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Student Not Found!"));
    }

    public void addStudent(Student student){
        repository.save(student);
    }

    public Student updateStudentById(Student student,int id){
        Student temp = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student Not Found"));
        temp.setName(student.getName());
        temp.setAge(student.getAge());
        temp.setGender(student.getGender());
        return repository.save(temp);
    }

    public Student updateStudent(Student student){
        if (repository.existsById(student.getId()))
            return repository.save(student);
        else
            throw new ResourceNotFoundException("Not Found Student to Update");
    }

    public void deleteStudent(int id) {
        if (repository.existsById(id))
            repository.deleteById(id);
        else
            throw new ResourceNotFoundException("Not Found");
    }
}
