package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class beanImplementation {
public static void main(String[] args) {
	
	@SuppressWarnings("resource")
	ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfiguration.class);
	Student s1 = context.getBean(Student.class);
	s1.display();
}
}
