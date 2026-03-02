package com.lpu;

import org.springframework.stereotype.Component;

@Component
public class car implements Vehicle{
	
	private int id;
	private String name;
	

	@Override
	public void start() {
		System.out.println("car");
		
	}

	
	

}
