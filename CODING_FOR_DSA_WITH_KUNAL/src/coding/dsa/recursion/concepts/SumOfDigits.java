package coding.dsa.recursion.concepts;

public class SumOfDigits {

	public static void main(String... args) {

		int ans = findSumOfDigits(4325);
		System.out.println("Ans :: " + ans);
		
		System.out.println("findProductOfDigits :: " + findProductOfDigits(4325));
	}

	// 4325
	public static int findSumOfDigits(int n) {

		if (n < 1) {
			return 0;
		}

		return n % 10 + findSumOfDigits(n / 10);
	}

	public static int findProductOfDigits(int n) {

		if (n < 1) {
			return 1;
		}

		return n % 10 * findProductOfDigits(n / 10);
	}
}
