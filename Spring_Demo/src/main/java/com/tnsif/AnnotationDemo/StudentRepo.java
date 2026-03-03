package com.tnsif.AnnotationDemo;

import org.springframework.stereotype.Component;

@Component

public class StudentRepo {

	public String getStudentName() {
		return "Hello";
	}

}