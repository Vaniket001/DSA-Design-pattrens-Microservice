package com.dsa.maths;

public class MathsForDsa {

	public static void main(String[] args) {
		
		System.out.println("decimalToBinary :: " + decimalToBinary(15));
		System.out.println("decimalToAnyBase :: " + decimalToAnyBase(15,2));
		
		System.out.println("binaryToDecimal :: " + binaryToDecimal(1111));
		System.out.println("binaryToAnyBase :: " + binaryToAnyBase(1111,2)); 
		
		System.out.println("reverseNum :: " + reverseNum(2315));
		
		System.out.println("power :: " + power(3,4));
		System.out.println("power1 :: " + power1(3,4));

	}

	public static int decimalToBinary(int decimalNum) {
		
		int ans = 0;
		int power = 0;
		while(decimalNum > 0) {
			
			int reminder = decimalNum%2;
			decimalNum /= 2;
			ans += reminder*Math.pow(10, power);
			power++;
		}
		return ans;
	}
	
	public static int decimalToAnyBase(int decimalNum, int base) {
		
		int power =0;
		int result =0;
		while(decimalNum > 0) {
			int reminder = decimalNum % base;
			decimalNum /= base;
			
			result += reminder * Math.pow(10, power);
			power++;
		}
		
		return result;
	}
	
	public static int binaryToDecimal(int binaryNum) {
		
		int power =0;
		int result =0;
		while(binaryNum > 0) {
			int lastDigit = binaryNum%10;
			binaryNum /= 10;
			result += lastDigit * Math.pow(2,power);
			power++;
		}
		
		return result;
	}
	
	public static int binaryToAnyBase(int binaryNum, int base) {
		
		int power =0;
		int result =0;
		while(binaryNum > 0) {
			int lastDigit = binaryNum%10;
			binaryNum /= 10;
			result += lastDigit * Math.pow(base,power);
			power++;
		}
		
		return result;
	}
	
	public static int reverseNum(int num) {
		int result =0;
		
		while(num > 0) {
			int lastDigit = num % 10;
			num /= 10;
			result = result*10 + lastDigit;
		}
				
		return result;		
	}
	
	public static double power(int num, int power) {
		int ans =1;
		for(int i = 0; i < power ; i++) {
			ans *= num;
		}
		return ans;
	}
	
	public static double power1(int num, int power) {
		int result =1;
		
		while(power > 0) {
			if(power % 2 != 0) {
				result *= num;
			}
			power /= 2;
			num *= num;
		}
		return result;
	}
}
