package com.shashcode.recursion;

public class DecimalToBinary {

	public static void main(String[] args) {

		System.out.println(convertToBinary(16,0,1));
		System.out.println(convertToBinary(15,0,1));
	}
	
	public static int convertToBinary(int num, int ans, int place) {
		if(num == 0) {
			return ans;
		}
		return convertToBinary(num/2, ans+ (num%2)*place, place*10);
	}

}
