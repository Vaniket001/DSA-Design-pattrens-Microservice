package com.project.recurssion;

public class Subsequence {

	public static void main(String[] args) {
		
		String str = "aabccbacba";
		char ch = 'c';
		System.out.println("removeALetter :: " + removeALetter(str, ch));
		
		System.out.println("skipElement :: " + skipElement(str, ch));
	}
	
	public static String removeALetter(String str, char ch) {
		return removeALetter(str, ch, "", 0);
	}
	
	private static String removeALetter(String str, char ch, String ans, int index) {
		if(index == str.length()) {
			return ans;
		}
		if(str.charAt(index) != ch) {
			return removeALetter(str, ch, ans + str.charAt(index), ++index);
		}else {
			return removeALetter(str, ch, ans, ++index);
		}
	}
	
	public static String skipElement(String str, char skipChar) {
		if(str.isEmpty()) {
			return "";
		}
		char ch  = str.charAt(0);
		if(ch != skipChar) {
			return ch + skipElement(str.substring(1), skipChar);
		}
		return skipElement(str.substring(1), skipChar);
	}

}
