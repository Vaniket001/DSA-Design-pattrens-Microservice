package com.project.heap;

import java.util.Arrays;

public class BuildMaxHeap {

	public static void main(String[] args) {
		int arr[] = {10, 3, 8, 9, 5, 13, 18, 14, 11, 70};
		System.out.println(Arrays.toString(arr));
		
		BuildMaxHeap maxHeap = new BuildMaxHeap();
//		maxHeap.buildMaxHeap(arr, arr.length);
//		
//		System.out.println(Arrays.toString(arr));
//		
//		maxHeap.heapSort(arr, arr.length);
//		
//		System.out.println(Arrays.toString(arr));
		
		maxHeap.heapSort(arr);
		System.out.println(Arrays.toString(arr));
	}
	
	public void heapSort(int[] arr) {
		buildMaxHeap(arr, arr.length);
		heapSort(arr, arr.length);
	}
	
	public void heapSort(int[] arr, int n) {
		for(int i = n - 1; i >= 0; i--) {
			swap(arr, 0, i);
			heapify(arr, 0, i);
		}
	}
	
	public void buildMaxHeap(int[] arr, int n) {
		
		for(int i = n / 2 - 1; i >= 0; i--) {
			heapify(arr, i, n);
		}
	}

	private void heapify(int[] arr, int idx, int n) {
		int maxIdx = idx;
		int leftIdx = 2 * maxIdx + 1;
		int rightIdx = 2 * maxIdx + 2;
		
		if(leftIdx < n && arr[leftIdx] > arr[maxIdx]) {
			maxIdx = leftIdx;
		}
		if(rightIdx < n && arr[rightIdx] > arr[maxIdx]) {
			maxIdx = rightIdx;
		}
		
		if(maxIdx != idx) {
			swap(arr, maxIdx, idx);
			heapify(arr, maxIdx, n);
		}
	}

	private void swap(int[] arr, int idx1, int idx2) {
		int temp = arr[idx1];
		arr[idx1] = arr[idx2];
		arr[idx2] = temp;
	}
	
}
