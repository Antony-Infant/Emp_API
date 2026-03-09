package com.Anton.EmployeeCURD;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


@SpringBootApplication
public class EmployeeCurdApplication {

	public static void main(String[] args) {

		SpringApplication.run(EmployeeCurdApplication.class, args);

		ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

		EmployeeService employeeService = (EmployeeService) context.getBean("employeeService");

		System.out.println("Running Via XML File");
		employeeService.AddEmployee();

		ApplicationContext context1 = new AnnotationConfigApplicationContext(XmlToAnnotation.class);

		EmployeeService employeeService1 =  context1.getBean(EmployeeService.class);

		System.out.println("Running via Bean Configuration class");
		employeeService1.AddEmployee();


	}
}

