package com.coding.interview;

import java.util.Arrays;
import java.util.stream.IntStream;

public class PrintOneToHundred {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		printOneToHundred();
//		printOneToHundred1();

//		printNumbersWitoutLoops(1);
//		printNumbersWitoutLoops();
		
		printNumbersWitoutLoopsAndRecur();
	}

	// Without using any numbers...
	public static void printOneToHundred() {

		int one = 'a' / 'a';
		String val = "abcdefghij";
		for (int i = one; i <= val.length() * val.length(); i++) {
			System.out.println(i);
		}
	}

	// Without using any numbers...
	public static void printOneToHundred1() {

		int one = 'a' / 'a';

		// ACS Values -> a= 97, b=98, c=99, d=100
		for (int i = one; i <= 'd'; i++) {
			System.out.println(i);
		}
	}

	// Print 1 to 100 without using loops
	public static void printNumbersWitoutLoops(int n) {

		if (n > 100) {
			return;
		}
		System.out.println(n);
		printNumbersWitoutLoops(n + 1);
	}

	// Print 1 to 100 without using loops -> USING INSTREAM FUNCTION OF JAVA8
	public static void printNumbersWitoutLoops() {
		
		IntStream.range(1, 101).forEach(n-> System.out.println(n));
	}
	
	
	// Print 1 to 100 without using loops & recurrsion-> USING Array Fill Method
		public static void printNumbersWitoutLoopsAndRecur() {
			
			Object num[] = new Object[100];
			Arrays.fill(num, new Object() {
				int count =1;
				public String toString() {
					return Integer.toString(count++);
				}
			});
			
			System.out.println(Arrays.toString(num));
		}
}
