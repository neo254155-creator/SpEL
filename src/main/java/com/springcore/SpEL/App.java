package com.springcore.SpEL;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class App {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/SpEL/config.xml");
		
		spel ref=context.getBean("spel",spel.class);
		System.out.println(ref);

	
	}
}