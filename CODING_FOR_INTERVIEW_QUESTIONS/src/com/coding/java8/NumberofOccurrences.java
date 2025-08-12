package com.coding.java8;

public class NumberofOccurrences {

	public static void main(String[] args) {

		// Count the number of occurrence of a Character in a String...
		
		String str = "Testing Solutions";
		Long count = str.toLowerCase().chars().filter(e-> (char)e == 's').count();
		
		System.out.println("count :: " + count);
	}

}
