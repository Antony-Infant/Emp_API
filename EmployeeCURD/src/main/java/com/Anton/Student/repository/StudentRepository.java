package com.Anton.Student.repository;

import com.Anton.Student.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
//    List<Student> students = new ArrayList<>(Arrays.asList(
//            new Student(1,"Anton",20,'M'),
//            new Student(2,"Infant",25,'M'),
//            new Student(3,"Akash",23,'M'),
//            new Student(4,"Unknown",19,'F')
//    ));
}
