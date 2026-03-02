package com.lpu;

import org.springframework.stereotype.Component;

@Component
public class mango implements Fruit{

	@Override
	public void eat() {
		System.out.println("mango");
		
	}
	

}
