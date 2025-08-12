package com.coding.java8;

public class Test {

	public static void main(String[] args) {
		
	Hello hello = () -> System.out.println("Hello");
	hello.test();
	
	Sum sum = (a,b) -> a + b;
	System.out.println(sum.add(5, 7));
	}
}

 interface Hello{
	
	void test();
}
 
 interface Sum{
		
	int add(int a, int b);
}