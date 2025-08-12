package com.coding.finterface.predicates;

@FunctionalInterface
 interface Predicate<T extends Number>{// Bounded Parameterized Generic...
	  boolean test(T data);
 }

public class CustomPredicatesTest {

	public static void main(String[] args) {
		
		Predicate<Integer> p = (num)-> num> 100;
		System.out.println(p.test(37));
	}

}
