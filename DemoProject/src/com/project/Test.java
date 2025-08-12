package com.project;

public class Test {

	public static void main(String[] args) {

//		InterfaceA obj = new ClassA();
//		obj.print();
		
		InterfaceA i = () -> {System.out.println("Print method() of InterfaceA... Of Java8");};
		i.print();
		
		new ClassA().print1();
	}
}
