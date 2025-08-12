package com.coding.finterface.predicates;

import java.util.function.Predicate;

public class JoinPredicatesTest {

	public static void main(String[] args) {

		int nums[] = { 5, 1, 8, 14, 27, 85, 47, 56, 4, 21, 96, 46, 18, 22, 9 };

		Predicate<Integer> p1 = num -> num % 2 == 0;
		Predicate<Integer> p2 = num -> num > 20;

		// PREDICATES AND OPERATOR
		System.out.println("Numbers are even and greater than 20 :: " + System.lineSeparator());
		for (int num : nums) {
			// this AND OPERATOR
			if (p1.and(p2).test(num))
				System.out.print(num + ", ");
		}

		// PREDICATES OR OPERATOR
		System.out.println("\n\nNumbers are either even and greater than 20 :: " + System.lineSeparator());
		for (int num : nums) {
			// this OR OPERATOR
			if (p1.or(p2).test(num))
				System.out.print(num + ", ");
		}

		// PREDICATES NEGATE OPERATOR -> negate is doing opposite of the expression
		System.out.println("\n\nNumbers are opposite of even i.e. OOD numbres :: " + System.lineSeparator());
		for (int num : nums) {
			// this NEGATE OPERATOR
			if (p1.negate().test(num))
				System.out.print(num + ", ");
		}

	}

}
