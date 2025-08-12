package com.project.binary;

import java.util.Arrays;

public class RowColMatrix {

	public static void main(String[] args) {
		
		int[][] arr = {
				{5,10,15,20},
				{7,12,18,25},
				{8,19,27,35},
				{9,22,45,51}
		};
		
		int target = 19;
		System.out.println("search :: " + Arrays.toString(search(arr, target)));
	}
	
	public static int[] search(int[][] arr, int target) {
		int r = 0;
		int c = arr[0].length - 1;
		while(r < arr.length && c >= 0) {
			if(arr[r][c] == target) {
				return new int[] {r,c};
			}
			if(target > arr[r][c]) {
				r++;
			}else {
				c--;
			}
		}
		return new int[] {-1,-1};
	}

}
