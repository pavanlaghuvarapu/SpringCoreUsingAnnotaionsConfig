package com.lpu;

import org.springframework.stereotype.Component;

@Component
public interface Vehicle {
	
	 void start() {
		System.out.println("Vehicle");
	}

}
