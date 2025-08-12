package com.coding.defaultmethod;

public interface InterfaceB {
	
	void printB(String str);
	
	default void printB() {
		System.out.println("Printing Default Method B");
	}
	
	static void staticPrintB() {
		System.out.println("Printing Static Method B");
	}

	default void print() {
		System.out.println("Printing Default Method OF INTERFACE B");
	}
}
