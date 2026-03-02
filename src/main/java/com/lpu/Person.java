package com.lpu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component(value = "per")
public class Person {
	@Value("108")
	private int id;
	@Value("pavan")
	private String name;
	
	@Autowired
	@Qualifier(value = "mango")
	private Fruit fruit;
	
public Fruit getFruit() {
		return fruit;
	}
	public void setFruit(Fruit fruit) {
		this.fruit = fruit;
	}

	//	@Autowired
	private Adhar adhar;
	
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
	public Adhar getAdhar() {
		return adhar;
	}
	
	@Autowired
	public void setAdhar(Adhar adhar) {
		this.adhar = adhar;
	}
	

}

