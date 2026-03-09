package com.Anton.Student;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class StudentRepository {
    List<Student> students = new ArrayList<>(Arrays.asList(
            new Student(1,"Anton",20,'M'),
            new Student(2,"Infant",25,'M'),
            new Student(3,"Akash",35,'M'),
            new Student(4,"Unknown",19,'F')
    ));
}
