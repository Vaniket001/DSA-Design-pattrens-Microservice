package com.coding.defaultmethod;

public class Test implements InterfaceA, InterfaceB {

	public static void main(String... args) {
		InterfaceA.staticPrintA();
		InterfaceB.staticPrintB();
		
		new Test().printA();
		new Test().printB();
		
		staticPrintA();
		
		System.out.println("--------------");
		new Test().print();
		
	}

	@Override
	public void printA(String str) {
		System.out.println("Parameter printA :: " + str);
	}

	@Override
	public void printB(String str) {
		System.out.println("Parameter printB :: " + str);
	}
	
	static void staticPrintA() {
		System.out.println("Printing Static Method A : Overring...");
	}
	
	public void printA() { 
		System.out.println("Printing Default Method A : Overring... ");
	}

	@Override
	public void print() {
		// TODO Auto-generated method stub
		InterfaceA.super.print();
		InterfaceB.super.print();
	}

}
