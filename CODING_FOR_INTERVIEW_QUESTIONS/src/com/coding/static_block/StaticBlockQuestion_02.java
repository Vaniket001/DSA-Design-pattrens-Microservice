package com.coding.static_block;

public class StaticBlockQuestion_02 {
	
	/* Q2. How can we run a java program without making any object? */
	


	public static void main(String args[]) {
		System.out.println("Main Method calling...");
		test();
		StaticBlockQuestion_02.test();
		cover();
	}
	
	public static void test() {
		System.out.println("Static Method testing...");
	}
	
	public static void cover() {
		System.out.println("Cover Method testing...");
		test();
	}
	
	static {
		System.out.println("Static Block...");
	}
}
