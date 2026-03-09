package com.Anton.EmployeeCURD;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class XmlToAnnotation {

    @Bean
    public Employee employee(){
        return new Employee();
    }

    @Bean
    public  EmployeeService employeeService1(){
        return new EmployeeService(employee());
    }



}
