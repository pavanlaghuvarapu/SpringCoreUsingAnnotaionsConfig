package com.lpu;

//import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import objectinject.Person;

public class Driver {
	
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		
//		Student s = context.getBean("myStudent",Student.class);
////		s.study();
//		System.out.println(s.getId()+" "+s.getName());
//		
//		Employee e = context.getBean("emp",Employee.class);
//		e.work();
//		
//		
		Person p = context.getBean("per",Person.class);
//		System.out.println(p.getId()+" "+p.getName());
//		
//		 Adhar adhar= p.getAdhar();
		
		Fruit fruit = p.getFruit();
		fruit.eat();
		
		 
		 
//		 Car c = context.getBean("car",car.class);
		 
		 
	}
	

}
