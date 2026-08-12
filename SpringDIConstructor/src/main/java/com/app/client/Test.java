package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.config.SpringConfig;
import com.app.model.Student;

public class Test {
	public static void main(String[] args) {
		ApplicationContext ap = new AnnotationConfigApplicationContext(SpringConfig.class);
		Student s = ap.getBean("s1",Student.class);
		System.out.println(s.getRollno());
		System.out.println(s.getName());
		System.out.println(s.getAddr().getPincode());
		System.out.println(s.getAddr().getCityname());
		System.out.println(s.getSubject());
	}

}
