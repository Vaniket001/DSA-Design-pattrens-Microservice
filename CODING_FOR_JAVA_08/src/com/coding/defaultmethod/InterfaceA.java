package com.coding.defaultmethod;

public interface InterfaceA {
	
	void printA(String str);
	
	default void printA() {
		System.out.println("Printing Default Method A");
	}
	
	static void staticPrintA() {
		System.out.println("Printing Static Method A");
	}

	default void print() {
		System.out.println("Printing Default Method OF INTERFACE A");
	}
}
