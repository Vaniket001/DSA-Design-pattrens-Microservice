package com.shashcode.recursion;

public class Reverse {

	public static void main(String[] args) {
		
		System.out.println("reverse :: " + reverseNum(19030,0));
		reverseNum(123, 0);
		
		System.out.println("reverseString :: " + reverseString("Aniket", 0, ""));
	}
	
	public static int reverseNum(int num, int ans) {
		if(num == 0) {
			return ans;
		}
		return reverseNum(num/10, ans * 10 + num%10);
	}
	
	public static void reverseNum1(int num, int ans) {
		if(num == 0) {
			System.out.println(ans);
			return;
		}
		reverseNum(num/10, ans * 10 + num%10);
	}
	
	public static String reverseString(String str, int i, String ans) {
		
		if(i == str.length()) {
			return ans;
		}
		return reverseString(str, i+1, ans + str.charAt(str.length() -1 -i));
		
	}

}
