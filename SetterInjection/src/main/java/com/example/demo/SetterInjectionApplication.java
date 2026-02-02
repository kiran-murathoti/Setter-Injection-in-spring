package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SetterInjectionApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(SetterInjectionApplication.class, args);
		
		Student s = ac.getBean(Student.class);
		s.study();
		s.useLaptop();
	}

}
