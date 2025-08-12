package com.coding.arrays;

import java.util.Arrays;

public class SiftZeroToRight {

	public static void main(String[] args) {

		int arr[] = { 2, 0, 0, 5, 1, 0, 4, 0 };
		System.out.println("shiftZeroToRight :: " + Arrays.toString(shiftZeroToRight(arr)));
		System.out.println("shiftZeroToRight2 :: " + Arrays.toString(shiftZeroToRight2(arr)));
	}

	public static int[] shiftZeroToRight(int arr[]) {

		int resultArr[] = new int[arr.length];
		int j = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				resultArr[j] = arr[i];
				j++;
			}
		}
		return resultArr;
	}

	// Without creating new array
	public static int[] shiftZeroToRight2(int arr[]) {
		int j = 0;
		for(int i =0 ; i<arr.length; i++) {
			if(arr[i] != 0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}
		return arr;
	}

}
