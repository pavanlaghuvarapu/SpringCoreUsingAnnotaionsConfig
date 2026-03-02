package com.lpu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Pilladu {
	@Id
	private int id;
	private String name;
	
	Pilladu(){
		
	}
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
	
	

}
