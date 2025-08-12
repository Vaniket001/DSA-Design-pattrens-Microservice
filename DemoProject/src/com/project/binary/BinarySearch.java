package com.project.binary;

import java.util.Arrays;

public class BinarySearch {

	public static void main(String[] args) {
		
		int[] arr = {5,10,12,15,16,23,31,45,50};
		int[] descArr = {50,45,31,23,16,15,12,10,5};
		int target = 71;
		
		System.out.println("binarySearch :: " + Arrays.toString(binarySearch(arr, target)));
		System.out.println("binarySearchInSortedArray :: " + Arrays.toString(binarySearchInSortedArray(descArr, target)));
		System.out.println("ceiling :: " + Arrays.toString(ceiling(arr,target)));
		System.out.println("floor :: " + Arrays.toString(floor(arr,target)));
		System.out.println("findSqureRoot :: " + findSquareRoot(26));
	}
	
	public static int[] binarySearch(int[] arr, int target) {
		int start = 0;
		int end = arr.length - 1;
		int mid;
		while(start <= end) {
			mid = start + (end - start)/2;
			if(arr[mid] == target) {
				return new int[] {mid, arr[mid]};
			}
			if(arr[mid] > target) {
				end = mid - 1;
			}else {
				start = mid + 1;
			}
		}
		return new int[]{-1,-1};
	}
	
	public static int[] binarySearchInSortedArray(int[] arr, int target) {
		int start = 0;
		int end = arr.length - 1;
		boolean isAsc = arr[start] < arr[end];
		int mid;
		while(start <= end) {
			 mid = start + (end - start)/2; 
			 if(target == arr[mid]) {
				 return new int[] {mid, arr[mid]};
			 }
			 if(isAsc) {
				 if(arr[mid] > target) {
					 end =  mid - 1;
				 }else {
					 start = mid + 1;
				 }
			 }else {
				 if(arr[mid] > target) {
					 start = mid + 1;
				 }else {
					 end =  mid - 1;
				 }
			 }
		}
		return new int[] {-1,-1};
	}
	
	public static int[] ceiling(int[] arr, int target) {
		if(target > arr[arr.length - 1]) {
			return new int[] {-1,-1};
		}
		int start =  0;
		int end = arr.length - 1;
		int mid;
		while(start <= end) {
			mid = start + (end - start)/2;
			if(arr[mid] == target) {
				return new int[] {mid, arr[mid]};
			}
			if(arr[mid] > target) {
				end = mid - 1;
			}else {
				start = mid + 1;
			}
		}
		return new int[] {start, arr[start]};
	}
	
	public static int[] floor(int[] arr, int target) {
		if(target < arr[arr.length - 1]) {
			return new int[] {-1,-1};
		}
		int start =  0;
		int end = arr.length - 1;
		int mid;
		while(start <= end) {
			mid = start + (end - start)/2;
			if(arr[mid] == target) {
				return new int[] {mid, arr[mid]};
			}
			if(arr[mid] > target) {
				end = mid - 1;
			}else {
				start = mid + 1;
			}
		}
		return new int[] {end, arr[end]};
	}
	
	public static int findSquareRoot(int num) {
		if(num == 0 || num == 1) {
			return num;
		}
		int start = 1;
		int end = num/2;
		int mid;
		int ans = 0;
		while(start <= end) {
			mid = start + (end - start)/2;
			if(mid <= num / mid) {
				ans = mid;
				start = mid + 1;
			}else {
				end = mid - 1;
			}
		}
		return ans;
	}

}
