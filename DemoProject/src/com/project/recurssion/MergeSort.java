package com.project.recurssion;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		int[] arr = {5,3,9,45,14,29,12};
		System.out.println(Arrays.toString(arr));
		
//		arr = mergeSorting(arr);
//		System.out.println(Arrays.toString(arr));
		
		mergeSortInPlace(arr, 0, arr.length);
		System.out.println(Arrays.toString(arr));
	}
	
	public static int[] mergeSorting(int[] arr) {
		if(arr.length == 1) {
			return arr;
		}
		
		int mid = arr.length/2;
		int[] left = mergeSorting(Arrays.copyOfRange(arr, 0, mid));
		int[] right = mergeSorting(Arrays.copyOfRange(arr, mid, arr.length));
		
		return merge(left, right);
	}
	
	private static int[] merge(int[] first, int[] second) {
		int i = 0;
		int j = 0;
		int k = 0;
		int arr[] = new int[first.length + second.length];
		while(i < first.length && j < second.length) {
			if(first[i] < second[j]) {
				arr[k] = first[i];
				i++;
			}else {
				arr[k] = second[j];
				j++;
			}
			k++;
		}
		while(i <  first.length) {
			arr[k] = first[i];
			i++;
			k++;
		}
		while(j <  second.length) {
			arr[k] = second[j];
			j++;
			k++;
		}
		return arr;
	}
	
	public static void mergeSortInPlace(int[] arr, int start, int end) {
		if(end - start == 1) {
			return;
		}
		
		int mid = start + (end - start)/2;
		mergeSortInPlace(arr, 0, mid);
		mergeSortInPlace(arr, mid, end);
		
		mergeInPlace(arr, start, mid, end);
	}

	private static void mergeInPlace(int[] arr, int start, int mid, int end) {
		int i = start;
		int j = mid;
		int k = 0;
		int mix[] = new int[end - start];
		while(i < mid && j < end) {
			if(arr[i] < arr[j]) {
				mix[k] = arr[i];
				i++;
			}else {
				mix[k] = arr[j];
				j++;
			}
			k++;
		}
		
		while(i < mid) {
			mix[k] = arr[i];
			i++;
			k++;
		}
		while(j < end) {
			mix[k] = arr[j];
			j++;
			k++;
		}
		
		for(int a = 0; a < mix.length; a++) {
			arr[start + a] = mix[a];
		}

	}

}
