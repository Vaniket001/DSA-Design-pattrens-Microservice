package com.gigs.dsa.maths;

public class Power {

	public static void main(String[] args) {
		
		int x =3;
		int n = 5;

		System.out.println("findPowerOfANumber :: " + findPowerOfANumber(x, n));
		System.out.println("findPowerOfANumberRecur :: " + findPowerOfANumberRecur(x,n));
		System.out.println("findPowerOfANumber1 :: " + findPowerOfANumber1(x,n));

	}

	public static int findPowerOfANumber(int x, int n) {

		int res = 1;
		for (int i = 0; i < n; i++) {
			res *= x;
		}

		return res;
	}

	public static int findPowerOfANumberRecur(int x, int n) {

		if(n == 0) {
			return 1;
		}
		
		int temp = findPowerOfANumberRecur(x , n/2);
		temp *=temp;
		if(n%2 == 0) {
			return temp;
		}else {
			return temp*x;
		}
	}
	
	// Most Efficient solution...
	public static int findPowerOfANumber1(int x, int n) {

		int res = 1;
		while(n > 0) {
			
			if(n%2 == 1) {
				res *=x;
			}
			x *=x;
			n /=2;
		}

		return res;
	}
}
