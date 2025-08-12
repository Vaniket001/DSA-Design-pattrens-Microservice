package com.coding.finterface.function;

import java.util.function.Function;

public class FunctionTest {

	public static void main(String[] args) {
		
		Function<Integer, Integer> f = num -> num * num;
		
		System.out.println("Square of a number : " + f.apply(6));
		
		Function<String, String> upperCase = str -> str.toUpperCase();
		
		System.out.println("Upper case for names :: " + upperCase.apply("Aniket"));
		
		Function<String, Integer> length = str-> str.length();
		
		System.out.println("Length of the String : " + length.apply("Aniket"));
	}

}
