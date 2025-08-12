package com.shashcode.recursion;

public class TotalPossibleUniquePaths {

	public static void main(String[] args) {
		
		int row  = 3;
		int col = 2;
		
		System.out.println("uniquePaths :: " + uniquePaths(row-1,col-1));
	}

	public static int uniquePaths(int m, int n) {
		
		if(m == 0 || n ==0) {
			return 1;
		}
		return uniquePaths(m-1, n) + uniquePaths(m, n-1);
	}

}
