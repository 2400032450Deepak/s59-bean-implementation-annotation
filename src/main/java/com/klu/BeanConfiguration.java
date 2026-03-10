package com.klu;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration
{
	@Bean
   public Course course() {
	   return new Course();
   }
	@Bean
	public Student student() {
		return new Student();
	}
}
