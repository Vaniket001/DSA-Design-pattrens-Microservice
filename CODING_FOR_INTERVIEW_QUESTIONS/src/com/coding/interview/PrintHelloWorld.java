package com.coding.interview;

public class PrintHelloWorld {

	public static void main(String[] args) {

		// PRINT HELLO WORLD WITHOUT SEMI COLON i.e. -> ;

		// 1 way
		if (System.out.printf("Hello World" + "\n") == null) {
		}

		// 2 way
		if (System.out.append("Hello World" + "\n") == null) {
		}

		// 3 way
		if (System.out.printf("Hello World" + "\n").equals(null)) {
		}
		if (System.out.append("Hello World" + "\n").equals(null)) {
		}
		
		// 4 way (No semi colon with System.out.println)
		for(int i =0 ; i<1; System.out.println("Hello World")) {
			i++;
		}

	}

}
