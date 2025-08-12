package com.project.recurssion;

public class CyclicBinarySearch {

	public static void main(String[] args) {

		int[] arr = {7,9,12,15,17,23,30,2,4,5,6};
		
		System.out.println("cyclicBinarySearch :: " + cyclicBinarySearch(arr, 4));
	}
	
	public static int cyclicBinarySearch(int[] arr, int target) {
		return cyclicBinarySearch(arr, target, 0, arr.length-1);
	}
	private static int cyclicBinarySearch(int[] arr,int target, int start, int end) {
		if(start > end) {
			return -1;
		}
		int mid = start + (end - start)/2;
		if(arr[mid] == target) {
			return mid;
		}
		if(arr[start] <= arr[mid]) {
			if(target >= arr[start] && target < arr[mid]) {
				return cyclicBinarySearch(arr, target, start, mid-1);
			}else {
				return cyclicBinarySearch(arr, target, mid + 1, end);
			}
		}
		
		if(target > arr[mid] && target <= arr[end]) {
			return cyclicBinarySearch(arr, target, mid + 1, end);
		}
		return cyclicBinarySearch(arr, target, start, mid-1);
	}

}
