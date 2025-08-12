package coding.dsa.bitwise;

public class PowerOfANumber {

	public static void main(String[] args) {

		int base = 3;
		int power = 5; 
		
		System.out.println("findPowerOfANumber :: " + findPowerOfANumber(base, power));
	}

	public static int findPowerOfANumber(int base, int power) {

		int ans = 1;
		while (power > 0) {
			if ((power & 1) == 1) {
				ans *= base;
			}
			base *= base;
			power = power >> 1;
		}

		return ans;

	}

}
