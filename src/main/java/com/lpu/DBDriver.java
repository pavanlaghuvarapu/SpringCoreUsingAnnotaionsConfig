package com.lpu;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DBDriver {
	
	
	public static void main(String[] args) {
//		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
//		EntityManager em = emf.createEntityManager();
//		EntityTransaction et = em.getTransaction();
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		
		DBConnection db = context.getBean(DBConnection.class);
		
//		Pilladu p = new Pilladu();
//		p.setId(101);
//		p.setName("pavan");
//		et.begin();
//		
//		p.setId(101);
//		p.setName("pavan");
		db.fetchdata();
		context.close();
	}

}
