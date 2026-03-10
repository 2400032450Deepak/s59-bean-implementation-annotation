package com.klu;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	@Autowired
	Course course;
    public void display() {
    	System.out.println("Course Name is"+ course.getCourseName());
    }
}
