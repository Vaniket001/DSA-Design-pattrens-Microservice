package com.project.recurssion;

public class BinarySearchRecursion {

	public static void main(String[] args) {
		
		int[] arr = {3,5,8,12,17,18,35,51};
		System.out.println("Search Index :: " + search(arr, 12, 0, arr.length -1));

	}
	
	public static int search(int[] arr, int target, int start, int end) {
		if(start > end) {
			return -1;
		}
		int mid = start + (end - start)/2;
		if(arr[mid] == target) {
			return mid;
		}
		if(arr[mid] > target) {
			return search(arr, target, start, mid - 1);
		}
		return search(arr, target, mid + 1, end);
	}

}
