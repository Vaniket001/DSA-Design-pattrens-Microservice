package com.coding.patterns;

public class AlphabetPatterns {

	public static void main(String... args) {
//		printAlphabetTriangle(7, 65);
		printAlphabetTriangleWithSameCharInARow(7,65);
		
		System.out.println("\"Hi, \"My name is Aniket\"\"");
		System.out.println("'Hi, \"My name is Aniket\"'");
	}

//	static int alpha = 65;
	public static void printAlphabetTriangle(int row, int alpha) {

		for (int i = 1; i <= row; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print((char) (alpha - 1 + j)+ " ");
			}
			System.out.println();
		}
	}

	public static void printAlphabetTriangleWithSameCharInARow(int row, int alpha) {

		for (int i = 1; i <= row; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print((char) (alpha) + " ");
			}
			alpha++;
			System.out.println();
		}
	}
}
