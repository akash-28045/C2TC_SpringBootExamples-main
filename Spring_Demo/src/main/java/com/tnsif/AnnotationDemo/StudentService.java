package com.tnsif.AnnotationDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StudentService {

	private final StudentRepo repo;
	
	@Autowired
	public StudentService(StudentRepo repo) {
		this.repo = repo;
	}
	public void displayStudent() {
		System.out.println("Student Name : "+repo.getStudentName());
	}

}