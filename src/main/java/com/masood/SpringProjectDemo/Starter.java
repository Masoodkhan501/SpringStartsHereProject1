package com.masood.SpringProjectDemo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Starter {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = 
				new AnnotationConfigApplicationContext(ProjectConfig.class);
		
		Parrot rio = context.getBean(Parrot.class);
		System.out.println(rio.getName());
		context.close();
	}
}
