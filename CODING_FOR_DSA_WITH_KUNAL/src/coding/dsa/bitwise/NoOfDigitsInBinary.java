package coding.dsa.bitwise;

public class NoOfDigitsInBinary {

	public static void main(String[] args) {

		int n = 15; // 1111
		int base = 2;

		System.out.println("findNoOfDigitsForAnyBase :: " + findNoOfDigitsForAnyBase(n, base));
		
		System.out.println("findNoOfDigitsForAnyBase2 :: " + findNoOfDigitsForAnyBase2(n, base));

		System.out.println("findNoOfBinaryDigits :: " + findNoOfBinaryDigits(n));
	}

	// for any base
	public static int findNoOfDigitsForAnyBase(int num, int base) {

		if (num == 0) {
			return 1;
		}

		int count = 0;
		while (num > 0) {
			count++;
			num = num / base;
		}

		return count;
	}

	// for any base - Second Method
	public static int findNoOfDigitsForAnyBase2(int num, int base) {

		int ans = (int) ((Math.log(num)/Math.log(base)) + 1);

		return ans;
	}

	// Only for base 2
	public static int findNoOfBinaryDigits(int binaryNum) {

		int count = 0;
		while (binaryNum > 0) {
			count++;
			binaryNum = binaryNum >> 1;
		}

		return count;
	}

}
