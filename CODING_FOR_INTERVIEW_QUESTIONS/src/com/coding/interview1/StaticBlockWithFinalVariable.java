package com.coding.interview1;

public class StaticBlockWithFinalVariable {

	public static void main(String[] args) {
		
		System.out.println(Main.x);

	}
	
}

class Main {
	
	public static final int x = 100;
//	public static int x = 100;

	
	static {
		System.out.println("--------------------Main class static bock-------------");
	}

}
