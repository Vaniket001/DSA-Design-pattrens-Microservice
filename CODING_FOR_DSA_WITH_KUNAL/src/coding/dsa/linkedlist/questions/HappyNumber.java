package coding.dsa.linkedlist.questions;

public class HappyNumber {

	public static void main(String[] args) {

		System.out.println("isHappy :: " + isHappy(19));// Happy Number
		System.out.println("isHappy :: " + isHappy(10));// Not Happy Number
	}

	public static boolean isHappy(int n) {
		
		int slow = n;
		int fast = n;
		
		while(slow != 1 && fast != 1) {
			slow = findSquareSum(slow);
			fast = findSquareSum(findSquareSum(fast));
			if(slow != 1 && slow == fast) {
				return false;
			}
		}
		
		return true;
	}
	
	public static boolean isHappy2(int n) {
		
		int slow = n;
		int fast = n;
		
		do {
			slow = findSquareSum(slow);
			fast = findSquareSum(findSquareSum(fast));
		}while(slow != fast);
		
		if(slow == 1) {
			return true;
		}
		
		return false;
	}
	
	private static int findSquareSum(int num) {
		int sum =0;
		while(num != 0) {
			int lastDigit = num%10;
			num /= 10;
			sum += lastDigit * lastDigit;
		}
		return sum;
	}

}
