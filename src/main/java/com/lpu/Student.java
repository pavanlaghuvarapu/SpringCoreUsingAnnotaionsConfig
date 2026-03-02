package com.lpu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;

@Component(value = "myStudent")

public class Student {
	
	@Value("101")
	private int id;
	@Value("XYZ")
	private String name;
	
	@Autowired
	private Person person;
	
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void study() {
		System.out.println("stuying");
	}

}
