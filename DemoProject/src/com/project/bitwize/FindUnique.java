package com.project.bitwize;

public class FindUnique {

	public static void main(String[] args) {
		
		int[] arr = {3,7,3,4,1,4,6,7,1};
		System.out.println("findUnique :: " + findUnique(arr));
		// 25 - 11001
		System.out.println("findIthBit :: " + findIthBit(25, 3));// 0
		System.out.println("setIthBit :: " + setIthBit(25,3));// 29
		System.out.println("reSetIthBit :: " + reSetIthBit(25, 4));// 17
	}
	
	public static int findUnique(int[] arr) {
		int ans = 0;
		for(int num :  arr) {
			ans ^= num;
		}
		return ans;
	}
	
	public static int findIthBit(int num, int ith) {
		return (num & (1 << (ith - 1))) != 0 ? 1 : 0;
	}
	public static int setIthBit(int num, int ith) {
		return num | (1 << (ith - 1));
	}
	
	public static int reSetIthBit(int num, int ith) {
		return num & ~(1 << (ith - 1));
	}

}
