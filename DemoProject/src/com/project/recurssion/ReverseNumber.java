package com.project.recurssion;

public class ReverseNumber {

	public static void main(String[] args) {
 
		System.out.println("reverseNumber :: " + reverseNumber(1234));
	}
	
	public static int reverseNumber(int num) {
		return reverseNumber(num, 0);
	}
	
	private static int reverseNumber(int num, int ans) {
//		if(num % 10 == num) {
//			return ans*10 + num;
//		}
		if(num == 0) {
			return ans;
		}
		return reverseNumber(num/10, ans*10 + num%10);
	}

}
