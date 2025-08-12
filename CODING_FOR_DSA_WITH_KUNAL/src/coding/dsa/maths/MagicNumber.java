package coding.dsa.maths;

public class MagicNumber {

	public static void main(String[] args) {
		
		int n =6;
		System.out.println("findNthMagicNumber :: " + findNthMagicNumber(n));

	}
	
	public static int findNthMagicNumber(int n) {
		
		int base = 5;
		int ans = 0;
		
		while(n > 0) {
			int lastDigit = n & 1;
			n =n >> 1;
			ans += lastDigit * base;
			base *= 5;
		}
		
		return ans;
	}

}
