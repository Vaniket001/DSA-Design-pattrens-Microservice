package com.coding.finterface.predicates;

import java.util.function.Predicate;

public class PredicatesTest {

	public static void main(String ...args) {
		
		Predicate<Integer> p = num-> num>10;
		System.out.println(p.test(13));
		System.out.println(p.test(5));
		
		Predicate<String> p1 = str -> str.length() > 10;
		
		System.out.println("is length the String more than 10 -> " + p1.test("Aniket"));
		
		String[] names = {"Aniket", "Vikash","Joe" ,"Rao" ,"Piyush"};
		
		Predicate<String> isValideName = str -> str.length() > 4;
		for(String name : names) {
			if(isValideName.test(name)) {
				System.out.println(name);
			}
		}
	}
}
