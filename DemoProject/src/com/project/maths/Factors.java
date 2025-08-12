package com.project.maths;

public class Factors {

	public static void main(String[] args) {

		int n = 81;
		findFactors1(n);
		findFactors2(n);
	}
	public static void findFactors1(int n) {
		for(int i = 1; i <= n; i++) {
			if(n % i == 0)
			System.out.print(i + " ");
		}
		System.out.println();
	}
	public static void findFactors2(int n) {
		for(int i = 1; i * i <= n; i++) {
			if(n % i == 0)
			System.out.print(i != n / i ? i + " " + n /i + " " : i);
		}
		System.out.println();
	}

}
