package com.coding;


interface Demo {
	void test();
}

public class Test {

	public static void main(String[] args) {
		
		System.out.println("Welcome to java 8");
		
		Demo demo = () -> System.out.println("Hello");
		demo.test();
	}

}
