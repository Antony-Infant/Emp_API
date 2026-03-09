package com.Anton.EmployeeCURD;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    Employee employee;

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public EmployeeService(){}

    public EmployeeService(Employee employee){
        this.employee = employee;
    }

    public void AddEmployee(){
        System.out.println(employee.id +". "+employee.name+" Added!");
    }

}
