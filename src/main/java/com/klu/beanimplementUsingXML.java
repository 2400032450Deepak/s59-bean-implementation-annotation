package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class beanimplementUsingXML {
public static void main(String[] args) {
	
	@SuppressWarnings("resource")
	ApplicationContext context = new ClassPathXmlApplicationContext("beanconfig.xml");
	Student s2 = context.getBean(Student.class);
	s2.display();
}
}
