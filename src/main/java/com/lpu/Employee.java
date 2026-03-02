package com.lpu;
//
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component(value ="emp")

public class Employee {
	
	
	public void work() {
		System.out.println("Employee working");
	}

}
