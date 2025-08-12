package com.coding.string;

public class SubString {

	public static void main(String[] args) {
		
		// Find Sub String present in a String
		
		String str = "Hello Aniket How are You";
		String subStr = "are";
		
		//1.
		boolean isSubStrPresnet = str.indexOf(subStr) != -1;
		System.out.println("isSubStrPresnet :: " + isSubStrPresnet);
		
		//2.
		String[] strArr = str.split(" ");
		boolean isSubStrPresnet2 = false;
		for(int i = 0; i<strArr.length; i++) {
			if(strArr[i].equals(subStr)) {
				isSubStrPresnet2 = true;
				break;
			}
		}
		System.out.println("isSubStrPresnet1 :: " + isSubStrPresnet2);
		
		//3.
		boolean isSubStrPresnet3 = str.matches("(.*)" + subStr + "(.*)");
		System.out.println("isSubStrPresnet3 :: " + isSubStrPresnet3);

	}

}
