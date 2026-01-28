package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		   ApplicationContext ap = SpringApplication.run(Application.class, args);
		   Student st = ap.getBean(Student.class);
		   System.out.println(st.getId());
		   System.out.println(st.getName());
	}

}
