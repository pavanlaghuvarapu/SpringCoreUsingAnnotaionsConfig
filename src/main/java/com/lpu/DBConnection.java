package com.lpu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
@Component
public class DBConnection {
	

	private EntityManagerFactory emf ;
	public DBConnection() {
		System.out.println("object creation.");
		
	}
	
	@PostConstruct
	public void getCon() {
		emf = Persistence.createEntityManagerFactory("dev");
		
	}
	public void fetchdata() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		Pilladu p = new Pilladu();
		p.setId(102);
		p.setName("pavan");
		et.begin();
		
		em.persist(p);
		et.commit();
		Pilladu p1 = em.find(Pilladu.class,101);
		
		System.out.println("use bean bject");
	}
	@PreDestroy
	public void beandestroy() {
		emf.close();
		System.out.println("destroyed");
	}

}
