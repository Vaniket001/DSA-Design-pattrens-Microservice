package com.project;

@FunctionalInterface
public interface InterfaceA {
	
	void print();
	default void print1() {
		System.out.println();
	}

}
