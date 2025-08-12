package com.project.maths;

public class GCD_LCM {

	public static void main(String[] args) {

		int a = 6;
		int b = 18;
				
		System.out.println("gcd :: " + gcd(a, b));
		System.out.println("gcdRecurr :: " + gcdRecurr(a,b));
		System.out.println("lcm :: " + lcm(a,b));
	}
	
	public static int gcd(int a, int b) {
		while(a != 0) {
			int temp = b % a;
			b = a;
			a = temp;
			
		}
		return b;
	}
	
	public static int gcdRecurr(int a, int b) {
		if(a == 0) {
			return b;
		}
		return gcdRecurr(b % a, a);
	}
	public static int lcm(int a, int b) {
		return (a*b)/gcd(a,b);
	}

}
