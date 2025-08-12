package com.gigs.dsa.maths;

import java.util.ArrayList;
import java.util.List;

public class PrimeFactor {

	public static void main(String[] args) {

		int num = 75;
		
		System.out.println("findAllPrimeFactors :: " + findAllPrimeFactors(num)); // Least efficient Method
		System.out.println("findAllPrimeFactors2 :: " + findAllPrimeFactors2(num));
		System.out.println("findAllPrimeFactors3 :: " + findAllPrimeFactors3(num));// Most efficient Method

	}

	public static List<Integer> findAllPrimeFactors(int num) {

		List<Integer> primeFactors = new ArrayList<>();

		for (int i = 2; i <= num; i++) {
			if (isPrimeNumer(i)) {

				int n = i;
				while (num % n == 0) {
					primeFactors.add(i);
					n *= i;
				}
			}
		}
		return primeFactors;
	}

	public static List<Integer> findAllPrimeFactors2(int num) {

		List<Integer> primeFactors = new ArrayList<>();

		for (int i = 2; i * i <= num; i++) {
			while (num % i == 0) {
				primeFactors.add(i);
				num /= i;
			}
		}
		if (num > 1) {
			primeFactors.add(num);
		}
		return primeFactors;
	}

	public static List<Integer> findAllPrimeFactors3(int num) {

		List<Integer> primeFactors = new ArrayList<>();
		
		while(num % 2 == 0) {
			primeFactors.add(2);
			num /=2;
		}
		
		while(num % 3 == 0) {
			primeFactors.add(3);
			num /=3;
		}

		for (int i = 5; i * i <= num; i += 6) {
			while (num % i == 0) {
				primeFactors.add(i);
				num /= i;
			}
			while (num % (i+2) == 0) {
				primeFactors.add(i+2);
				num /= (i+2);
			}
		}
		if (num > 3) {
			primeFactors.add(num);
		}
		return primeFactors;
	}

	private static boolean isPrimeNumer(int num) {

		if (num == 1)
			return false;

		if (num == 2 || num == 3)
			return true;

		if (num % 2 == 0 || num % 3 == 0)
			return false;

		for (int i = 5; i * i <= num; i = i + 6) {
			if (num % i == 0 || num % (i + 2) == 0)
				return false;
		}

		return true;
	}

}
