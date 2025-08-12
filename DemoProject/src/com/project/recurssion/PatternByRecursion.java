package com.project.recurssion;

public class PatternByRecursion {

	public static void main(String[] args) {
		
		printTriangle1(4,0);

	}
	
//	public static void printTriangle(int r, int c) {
//		if(r == 0) {
//			return;
//		}
//		if(c == r) {
//			System.out.println();
//			printTriangle(r-1, 0);
//			return;
//		}
//		System.out.print("*");
//		printTriangle(r, c+1);	
//	}
	
	public static void printTriangle(int r, int c) {
		if(r == 0) {
			return;
		}
		if(c < r) {
			System.out.print("*");
			printTriangle(r, c + 1);
		}else {
			System.out.println();
			printTriangle(r - 1, 0);
		}
	}
	
	public static void printTriangle1(int r, int c) {
		if(r == 0) {
			return;
		}
		if(c < r) {
			printTriangle1(r, c + 1);
			System.out.print("*");
		}else {
			printTriangle1(r - 1, 0);
			System.out.println();
		}
	}

}
