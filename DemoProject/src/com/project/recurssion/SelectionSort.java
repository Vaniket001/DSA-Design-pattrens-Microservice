package com.project.recurssion;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

		int[] arr = {5,3,9,45,14,29,12};
		selectionSorting(arr, arr.length, 0, 0);
		System.out.println(Arrays.toString(arr));

	}

	private static void selectionSorting(int[] arr, int r, int c, int maxIndex) {
		if(r == 0) {
			return;
		}
		if(r > c) {
			if(arr[c] > arr[maxIndex]) {
				selectionSorting(arr, r, c + 1, c);
			}else {
				selectionSorting(arr, r, c + 1, maxIndex);
			}
		}else {
			int temp  = arr[maxIndex];
			arr[maxIndex] = arr[r - 1];
			arr[r - 1] = temp;
			selectionSorting(arr, r-1, 0, 0);
		}
	}

}
