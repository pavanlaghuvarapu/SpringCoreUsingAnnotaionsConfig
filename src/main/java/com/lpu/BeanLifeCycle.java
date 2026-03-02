//package com.lpu;
//
//import org.springframework.stereotype.Component;
//
//import jakarta.annotation.PostConstruct;
//import jakarta.annotation.PreDestroy;
//@Component
//public class BeanLifeCycle {
//	
//	
//	public BeanLifeCycle() {
//		System.out.println("instantiation of bean");
//		
//	}
//	@PostConstruct
//	public void init() {
//		System.out.println("init");
//		
//	}
//	
//	public void usebean() {
//		System.out.println("bean in use");
//	}
//	@PreDestroy
//	public void destroy() {
//		System.out.println("clean up code close connection and  destroy");
//		
//	}
//	
//
//}
