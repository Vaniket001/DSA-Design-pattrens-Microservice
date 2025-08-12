package com.project.recurssion;

public class Palindrome {

	public static void main(String[] args) {

		System.out.println("isPalindrom :: " + isPalindrom(12321));
		
		System.out.println("isStringPalindrom :: " + isStringPalindrom("abcba"));
	}
	
	public static boolean isPalindrom(int num) {
		return num == reverse(num, 0);
	}
	
	private static int reverse(int num, int rev) {
		if(num == 0) {
			return rev;
		}
		return reverse(num/10, rev * 10 + num%10);
	}
	
	public static boolean isStringPalindrom(String str) {
		return  isStringPalindrom(str, 0, str.length()-1);
	}
	
	private static boolean isStringPalindrom(String str, int start, int end) {
		if(start >= end) {
			return true;
		}
		if(str.charAt(start) != str.charAt(end)) {
			return false;
		}
		return isStringPalindrom(str, start +1 , end -1);
	}
}
