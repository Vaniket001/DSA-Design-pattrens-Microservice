package com.coding.interview;

public class TestNum {

	public static void main(String[] args) {
		
		/* Compare two int numbers (Integer Caching) */
		
		// -128 to 127 (If numbers will be in this range then num1 will be equal to num2 otherwise not)
		
		Integer num1 = 200;// try for 200 also
		Integer num2 = 200;
		
		if(num1 == num2) {
			System.out.println("Both are equal");
		}else {
			System.out.println("Both are not equal");
		}

	}

}
