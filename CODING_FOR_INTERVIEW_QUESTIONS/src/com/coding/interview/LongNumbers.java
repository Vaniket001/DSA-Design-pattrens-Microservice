package com.coding.interview;

public class LongNumbers {

	public static void main(String[] args) {
		
		/*
		 * Key Points: Data Type:
		 * 
		 * By default, integers in Java are treated as int, which has a maximum value of
		 * 2,147,483,647. Without L (longNumberWithoutL):
		 * 
		 * The calculation 1000 * 60 * 60 * 24 * 365 is performed using int data type
		 * because all the numbers are treated as int. The result exceeds the maximum
		 * value of int, leading to integer overflow. This means the result wraps around
		 * and produces an incorrect value. With L (longNumberWithL):
		 * 
		 * The 365L tells Java to treat 365 as a long type. When at least one operand in
		 * a calculation is long, the whole calculation is performed using long
		 * arithmetic. Since long has a much larger range (-9,223,372,036,854,775,808 to
		 * 9,223,372,036,854,775,807), the calculation completes without overflow and
		 * produces the correct result.
		 */
		
		long longNumberWitoutL = 1000*60*60*24*365;
		long longNumberWithL = 1000*60*60*24*365L;
		
		System.out.println(longNumberWitoutL); // 1471228928 -  Incorrect, due to integer overflow
		System.out.println(longNumberWithL); // 31536000000 - Correct, calculated using long
		
		

	}

}
