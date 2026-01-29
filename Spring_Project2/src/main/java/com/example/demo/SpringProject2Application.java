package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringProject2Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringProject2Application.class, args);
		
		// step 1 create object of the ClassPathXmlApplicationContext and pass the springconfigure path as a parameter
		ApplicationContext ac = new ClassPathXmlApplicationContext("springconfigure.cfg.xml");
		
		// step2 get the bean
		Employee employee = ac.getBean("Employee", Employee.class);
		
		System.out.println("Employee_ID" + employee.getEmployee_id());
		System.out.println("Employee_Name: " + employee.getEmployee_name());
		System.out.println("Employee_Salary: " + employee.getEmployee_salary());
	}

}
