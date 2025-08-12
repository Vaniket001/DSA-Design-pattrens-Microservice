package com.project.test;

import java.util.Arrays;

public class Sorting {

	public static void main(String[] args) {
		
		int[] arr1 = {5,3,7,1,9,8,4};
		int[] arr = {50,45,40,35,30,25};
		System.out.println("Array :: " + Arrays.toString(arr));
//		bubble(arr);
//		mergeSort(arr, 0, arr.length - 1);
//		quickSort(arr, 0, arr.length -1);
//		selectionSort(arr);
		insertionSort(arr);
		System.out.println("Sorting :: " + Arrays.toString(arr));
	}
	
	public static void bubble(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			boolean swapped = false;
			for(int j = 0; j < arr.length -1 -i; j++) {
				if(arr[j + 1] < arr[j]) {
					int temp = arr[j + 1];
					arr[j + 1] = arr[j];
					arr[j] = temp;
					swapped = true;
				}
			}
			if(!swapped) {
				return;
			}
		}
	}
	
	public static void mergeSort(int[] arr, int start, int end) {
		if(end - start  <= 0) {
			return;
		}
		int mid = start + (end - start)/2;
		mergeSort(arr, start, mid);
		mergeSort(arr, mid + 1, end);
		merge(arr, start, mid, end);
	}

	private static void merge(int[] arr, int start, int mid, int end) {
		int i = start;
		int j = mid + 1;
		int k = 0;
		int[] mix = new int[end - start + 1];
		while(i <= mid && j <= end) {
			if(arr[i] < arr[j]) {
				mix[k] = arr[i];
				i++;
			}else {
				mix[k] = arr[j];
				j++;
			}
			k++;
		}
		while(i <= mid) {
			mix[k] = arr[i];
			i++;
			k++;
		}
		while(j <= end) {
			mix[k] = arr[j];
			j++;
			k++;
		}
		
		for(int l = 0; l < mix.length; l++) {
			arr[start + l] = mix[l];
		}
	}
	
	public static void quickSort(int[] arr, int low, int high) {
		if(low >= high) {
			return;
		}
		int start = low;
		int end = high;
		int mid = start + (end - start)/2;
		int target = arr[mid];
		
		while(start <= end) {
			
			while(arr[start] < target) {
				start++;
			}
			while(arr[end] > target) {
				end--;
			}
			if(start <= end) {
				int temp = arr[start];
				arr[start] = arr[end];
				arr[end] = temp;
				start++;
				end--;
			}
		}
		quickSort(arr, low, end);
		quickSort(arr, start, high);
	}
	
	public static void selectionSort(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			int maxIndex = 0;
			int lastIndex =  arr.length - 1 - i;
			for(int j = 0; j < arr.length - i; j++) {
				if(arr[maxIndex] < arr[j]) {
					maxIndex = j;
				}
			}
			int temp = arr[maxIndex];
			arr[maxIndex] = arr[lastIndex];
			arr[lastIndex] = temp;
		}
	}
	
	public static void insertionSort(int[] arr) {
		for(int i = 0;i < arr.length - 1; i++) {
			for(int j = i + 1; j > 0; j--) {
				if(arr[j] < arr[j - 1]) {
					int temp = arr[j];
					arr[j] = arr[j -1];
					arr[j - 1] = temp;
				}else {
					break;
				}
			}
		}
	}

}
