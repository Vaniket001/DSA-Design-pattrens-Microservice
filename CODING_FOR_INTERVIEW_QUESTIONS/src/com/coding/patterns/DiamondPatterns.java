package com.coding.patterns;

public class DiamondPatterns {

	public static void main(String... args) {

//		printUpperTriangle(5);
//		printLowerTriangle(5);
		printDiamond(5);
	}
	
	public static void printDiamond(int row) {
		printUpperTriangle(row);
		printLowerTriangle(row-1);
	}

	public static void printUpperTriangle(int row) {

		for (int i = 1; i <= row; i++) {
			for (int j = 1; j <= row - i; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}

	public static void printLowerTriangle(int row) {

		for (int i = 1; i <= row; i++) {	
			for (int j = 1; j <= i; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= row + 1- i; j++) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}
}
