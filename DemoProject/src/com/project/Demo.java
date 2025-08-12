package com.project;

import java.util.Arrays;

public class Demo {

	public static void main(String[] args) {
		
		int[] arr = {5,2,9,12,51,23,53,31,28};
		
		System.out.println("mergeSort :: " +Arrays.toString(mergeSort(arr, 0, arr.length)));
	}
	
	public static int[] mergeSort(int[] arr, int s, int e) {
		if(e - s <= 1) {
			return Arrays.copyOfRange(arr, s, e);
		}
		
		int mid = s + (e - s)/2;
		int[] left = mergeSort(arr, s , mid);
		int[] right = mergeSort(arr, mid, e);
		return merge(left, right);
		
	}

	private static int[] merge(int[] left, int[] right) {
		int[] arr = new int[left.length + right.length];
		int i = 0;
		int j = 0;
		int k = 0;
		
		while(i < left.length && j < right.length) {
			if(left[i] < right[j]) {
				arr[k] = left[i];
				i++;
			}else {
				arr[k] = right[j];
				j++;
			}
			k++;
		}
		while(i < left.length) {
			arr[k] = left[i];
			i++;
			k++;
		}
		while(j < right.length) {
			arr[k] = right[j];
			j++;
			k++;
		}
		return arr;
	}

}
