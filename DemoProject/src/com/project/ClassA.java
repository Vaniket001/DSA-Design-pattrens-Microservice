package com.project;

public class ClassA implements InterfaceA {

	@Override
	public void print() {
		System.out.println("print method() of InterfaceA...");		
		print1();
	}

}
