package com.coding.java8;

import java.util.function.Function;
import java.util.stream.Collectors;

public class CharCount {

	public static void main(String[] args) {
		
//		String str = "WelcomeAgain";
		String str = "Welcome";
		
		str.chars().mapToObj(c->(char)c)
		           .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		           .forEach((k,v) -> System.out.println(k + " : " + v));

	}

}
