package com.lpu;


///singleton Class
public class College {
	
	private static final College cg = new College();
	
	private College() {
		System.out.println("constructor");
	}
	
//	public  static College getcg() {
//		if(cg==null) {
//			cg = new College();
//		}
//		return cg;
//	}
	
	
	
	}


