package com.Anton.Student.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor  // Replaces: public Student(){}
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue
    private int id;
    private String name;
    private int age;
    private char gender;
}
