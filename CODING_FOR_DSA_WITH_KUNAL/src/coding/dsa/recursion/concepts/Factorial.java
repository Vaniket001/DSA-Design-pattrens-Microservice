package coding.dsa.recursion.concepts;

public class Factorial {

	public static void main(String... args) {

		int ans = recursiveFatorial(5);
		System.out.println("Answer :: " + ans);
		
		System.out.println("recursiveSum ::  " + recursiveSum(5));
	}

	public static int recursiveFatorial(int n) {

		if (n <= 1) {
			return n;
		}

		int ans = n * recursiveFatorial(n - 1);
		return ans;
	}

	public static int recursiveSum(int n) {

		if (n <= 1) {
			return n;
		}

		int ans = n + recursiveSum(n - 1);
		return ans;
	}
}
