package com.coding.static_block;

public class StaticBlockQuestion_01 {
	
	/* Q1. Explain static blocks in java. */
	
	static {
		System.out.println("Static Block3");
	}

	public static void main(String args[]) {
		System.out.println("Main Method calling...");
	}
	
	static {
		System.out.println("Static Block1");
	}
	
	static {
		System.out.println("Static Block2");
	}
}
