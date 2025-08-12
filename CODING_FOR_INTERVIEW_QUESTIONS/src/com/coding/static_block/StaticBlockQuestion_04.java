package com.coding.static_block;

public class StaticBlockQuestion_04 {
	
	/* Q4. Is it possible to compile and run a java program without writing main() method ? */
	
//	static final int  age = 20;
	
	static  int  age = 20;
	
	static {
		System.out.println("Static Block1");
	}
	
	static {
		System.out.println("Static Block2");
	}
	
	static {
		System.out.println("Static Block3");
	}
}
