package com.gigs.dsa.maths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrimeNumber {

	public static void main(String[] args) {

		int n = 0;
		System.out.println("isPrimeNumber :: " + isPrimeNumber(n));
		System.out.println("isPrimeNumber1 :: " + isPrimeNumber1(n));
		System.out.println("isPrimeNumber2 :: " + isPrimeNumber2(n));
		
		System.out.println("findAllPrimeNumbers :: " + findAllPrimeNumbers(51));
		System.out.println("findAllPrimeBySieveOfEratosthenes :: " + findAllPrimeBySieveOfEratosthenes(51));
	}

	public static boolean isPrimeNumber(int n) {

		if (n <= 1)
			return false;

		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static boolean isPrimeNumber1(int n) {

		if (n <= 1)
			return false;

		for (int i = 2; i * i <= n; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static boolean isPrimeNumber2(int n) {

		if (n == 1)
			return false;

		if (n == 2 || n == 3)
			return true;

		if (n % 2 == 0 || n % 3 == 0) {
			return false;
		}

		for (int i = 5; i * i <= n; i += 6) {
			if (n % i == 0 || n % (i + 2) == 0) {
				return false;
			}
		}
		return true;
	}
	
	public static List<Integer> findAllPrimeNumbers(int num){
		
		List<Integer> ans = new ArrayList<>();
		for(int i =2; i<= num ; i++) {
			if(isPrimeNumber2(i)) {
				ans.add(i);
			}
		}
		return ans;
	}
	
	public static List<Integer> findAllPrimeBySieveOfEratosthenes(int num){
		
		boolean isPrime[] = new boolean[num +1];
		
		List<Integer> ans = new ArrayList<>();
		
		Arrays.fill(isPrime, true);
		isPrime[0] = false;
		isPrime[1] = false;
		
		for(int i = 2; i*i <= num; i++) {
			
			if(isPrime[i]) {
				for(int j = i*i ; j<=num; j +=i) {
					isPrime[j] = false;
				}
			}
		}
		for(int i=0 ; i<isPrime.length; i++) {
			if(isPrime[i]) {
				ans.add(i);
			}
		}
		return ans;
	}

}
