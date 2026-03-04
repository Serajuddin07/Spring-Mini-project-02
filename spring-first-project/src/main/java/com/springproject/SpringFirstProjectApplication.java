package com.springproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringFirstProjectApplication {

	public static void main(String[] args) {
	    SpringApplication.run(SpringFirstProjectApplication.class, args);

	    ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

	    Student student = (Student) context.getBean("student1");
	    Student student1 = (Student) context.getBean("student2");
	    Student student2 = (Student) context.getBean("student3");
	    Student student3 = (Student) context.getBean("student4");

	    System.out.println(student);
	    System.out.println(student1);
	    System.out.println(student2);
	    System.out.println(student3);
	}

}
