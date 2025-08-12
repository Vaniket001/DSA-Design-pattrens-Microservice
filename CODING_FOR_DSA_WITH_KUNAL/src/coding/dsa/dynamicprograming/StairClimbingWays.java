package coding.dsa.dynamicprograming;

public class StairClimbingWays {

	/*
	 * A child is climbing a staircase with n steps. The child can take either 1
	 * step or 2 steps at a time. Write a Java program to calculate the number of
	 * distinct ways the child can climb to the top of the staircase.
	 */
	public static void main(String[] args) {
		
		int nth = 5;
		System.out.println("countWays :: " + countWays(nth));
		System.out.println("countWaysRecursive :: " + countWaysRecursive(nth));
	}
	
	public static int countWays(int n) {
		
		int first = 1;
		int second = 1;
		int next = 0;
		
		if(n < 2) {
			return 1;
		}
		
		for(int i=2; i<=n; i++) {
			next = first + second;
			first = second;
			second = next;
		}
		return next;
	}
	public static int countWaysRecursive(int n) {
		
		int cache[] = new int[n+1];
		
		if(n < 2) {
			return 1;
		}
		
		if(cache[n] != 0) {
			return cache[n];
		}
		
		cache[n] = countWaysRecursive(n-1) + countWaysRecursive(n-2);
		
		return cache[n];		
	}

}
