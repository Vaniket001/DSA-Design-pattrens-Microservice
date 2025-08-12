package com.coding.patterns;

public class StarTrianglePatterns {

	public static void main(String... args) {
		
		printTriangleStarFirstHalf(5);
		printTriangleStarFirstHalfReverse(5);
		
		printTriangleStar(5);
		printTriangleStarReverse(4);
	}

	public static void printTriangleStar(int row) {

		for (int i = 1; i <= row; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	public static void printTriangleStarReverse(int row) {

		for (int i = 1; i <= row; i++) {
			for (int j = 1; j <= row +1 -i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void printTriangleStarFirstHalf(int row) {

		for (int i = 1; i <= row; i++) {
			for (int j = 1; j <= row-i; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void printTriangleStarFirstHalfReverse(int row) {

		for (int i = 1; i <= row; i++) {
			for (int j = 1; j <= i-1; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= row + 1-i ; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
