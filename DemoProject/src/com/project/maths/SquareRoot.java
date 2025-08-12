package com.project.maths;

public class SquareRoot {

	public static void main(String[] args) {

//		System.out.println("findSquareRoot :: " + findSquareRoot(80));
		System.out.println("findSquareRoot :: " + findSquareRoot(80, 3));
		
		// Newton Raphson method
		// sqrt(N) = (X + N/X)/2
		
		System.out.println("newtonRaphsonSqrt :: " + newtonRaphsonSqrt(82, 0.1));
	}
	
	public static int findSquareRoot(int num) {
		int low = 0;
		int high = num/2 + 1;
		while(low <= high) {
			int mid  = low + (high - low)/2;
			if(mid == num / mid) {
				return mid;
			}
			if(mid > num / mid) {
				high = mid - 1;
			}else {
				low = mid + 1;
			}
		}
		return high;
	}
	
	public static double findSquareRoot(int n, int p) {
		int low  = 0;
		int high = n;
		while(low <= high) {
			int mid = low + (high - low)/2;
			if(mid ==  n / mid) {
				return mid;
			}
			if(mid > n / mid) {
				high = mid - 1;
			}else {
				low = mid + 1;
			}
		}
		double root = high;
		double inc = 0.1;
		for(int i = 0; i < p; i++) {
			while(root * root <= n) {
				root += inc;
			}
			root -= inc;
			inc /= 10;
		}
		return root;
	}
	
	public static double newtonRaphsonSqrt(int n, double precision) {
		double x = n/2;
		double root = 0;
		while(true) {
			root = (x + n/x)/2;
			System.out.println("root :: " + root);
			if(Math.abs(root -x) <= precision) {
				break;
			}
			x = root;
		}
		return root;
	}

}
