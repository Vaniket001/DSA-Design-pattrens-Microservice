package com.project.maths;

import java.util.ArrayList;
import java.util.List;

public class PrimeNumber {

	public static void main(String[] args) {

//		System.out.println("isPrime :: " + isPrime(5));
		int num  = 40;
		boolean[] arr = new boolean[num + 1];
		System.out.println("findAllPrimes :: " + findAllPrimes(num, arr));
	}
	
	public static boolean isPrime(int num) {
		if(num <= 1) {
			return false;
		}
		for(int i = 2; i * i <= num; i++) {
			if(num % i == 0) {
				return false;
			}
		}
		return true;
	}
	public static List<Integer> findAllPrimes(int n, boolean[] arr){
		List<Integer> list = new ArrayList<>();
		for(int i = 2; i * i <= n; i++) {
			for(int j = i * 2; j <=n; j+=i) {
				arr[j] = true;
			}
		}
		for(int i = 2; i <= n; i++) {
			if(!arr[i]) {
				list.add(i);
			}
		}
		return list;
	}

}
