package coding.dsa.dynamicprograming;

public class Fibbonaci {

	public static void main(String[] args) {

		int num = 2;
		
		System.out.println("findNthFibbonaciNo :: " + findNthFibbonaciNo(num));
		System.out.println("findNthFibbonaciNoDP :: " + findNthFibbonaciNoDP(num));
		System.out.println("findNthFibbonaciNoDPPure :: " + findNthFibbonaciNoDPPure(num));
		System.out.println("findNthFibbonaci :: " + findNthFibbonaci(num));
	}

	// 0 1 1 2 3 5 8 13 21...
	public static int findNthFibbonaciNo(int n) {

		if (n < 2) {
			return n;
		}
		return findNthFibbonaciNo(n - 1) + findNthFibbonaciNo(n - 2);
	}

	// Top Down Approach
	public static int findNthFibbonaciNoDP(int n) {

		int cache[] = new int[n + 1];
		if (n < 2) {
			return n;
		}

		if (cache[n] != 0) {
			return cache[n];
		}
		cache[n] = findNthFibbonaciNo(n - 1) + findNthFibbonaciNo(n - 2);

		return cache[n];
	}

	// Down UP Approach
	public static int findNthFibbonaciNoDPPure(int n) {
		if(n < 2) {
			return n;
		}

		int cache[] = new int[n + 1];
		cache[0] = 0;
		cache[1] = 1;
		
		for(int i = 2; i<= n ;i++) {
			cache[i] = cache[i-1] + cache[i-2];
		}
		return cache[n];
	}
	
	// Efficient Solution 
	public static int findNthFibbonaci(int n) {
		
		int a =0;
		int b =1;
		int sum = 0;
		if(n <2) {
			return n;
		}
		for(int i = 2; i <= n; i++) {
			sum = a + b;
			a = b;
			b = sum;
		}
		
		return sum;		
	}
}
