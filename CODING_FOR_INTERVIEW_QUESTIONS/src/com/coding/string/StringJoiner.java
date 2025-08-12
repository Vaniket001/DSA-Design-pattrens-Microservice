package com.coding.string;

public class StringJoiner {

	public static void main(String args[]) {
		
		// [Aniket, Kumar, Singh]
		// Java 1.8 onwards concept...
		java.util.StringJoiner joiner = new java.util.StringJoiner(",", "[", "]");
		
		joiner.add("Aniket").add("Kumar").add("Singh");
		
		System.out.println(joiner);
	}
}
