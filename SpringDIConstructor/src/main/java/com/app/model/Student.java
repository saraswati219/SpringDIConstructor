package com.app.model;

import java.util.List;

public class Student {
	int rollno;
	String name;
	Address addr;
	List<String> subject;
	
	

	public Student(int rollno, String name, Address addr, List<String> subject) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.addr = addr;
		this.subject = subject;
	}



	public int getRollno() {
		return rollno;
	}



	public String getName() {
		return name;
	}



	public Address getAddr() {
		return addr;
	}



	public List<String> getSubject() {
		return subject;
	}
	

}
