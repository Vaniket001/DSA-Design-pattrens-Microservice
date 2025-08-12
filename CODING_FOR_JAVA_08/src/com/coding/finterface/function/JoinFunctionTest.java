package com.coding.finterface.function;

import java.util.function.Function;

public class JoinFunctionTest {

	public static void main(String[] args) {

		Function<Integer, Integer> f1 = num -> num *2;
		Function<Integer, Integer> f2 = num -> num *num;
		
//		Functional Chaining.... andThen() & compose()
		System.out.println(f1.andThen(f2).apply(2));
		System.out.println(f1.compose(f2).apply(5));// Compose perform the task in reverse order.
	}

}
