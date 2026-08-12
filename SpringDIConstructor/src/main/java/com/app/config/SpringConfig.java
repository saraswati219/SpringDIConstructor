package com.app.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.app.model.Address;
import com.app.model.Student;

@Configuration
public class SpringConfig {
	@Bean(name="adr")
	public Address addr()
	{
		Address a = new Address(45,"pune");
		return a;
	}
	
	@Bean(name="s1")
	public Student stu()
	{
		List<String> sub = new ArrayList<>();
		sub.add("java");
		sub.add("AI Gemini");
		Student s = new Student(21,"saraswati",addr(),sub);
		return s;
	}

}
