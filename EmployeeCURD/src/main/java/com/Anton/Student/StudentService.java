package com.Anton.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository repository;

    public List<Student> getAllStudents(){
        return  repository.students;
    }

    public Student getStudentById(int id){
        for (Student student: repository.students){
            if (student.getId() == id){
                return student;
            }
        }
        return null;
    }

    public void addStudent(Student student){
        repository.students.add(student);
    }

    public void updateStudent(Student student){
        int index = 0;
        for (Student s: repository.students){
            if (s.getId() == student.getId())
                index= s.getId();
        }
        repository.students.set(--index,student);
    }

    public void deleteStudent(int id){
        repository.students.remove(repository.students.stream().filter(s->s.getId()==id).findFirst().orElse(null));
    }


}
