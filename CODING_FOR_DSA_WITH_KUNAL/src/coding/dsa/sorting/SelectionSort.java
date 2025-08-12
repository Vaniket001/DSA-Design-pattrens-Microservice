package coding.dsa.sorting;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {
		
		int arr[] = {9,5,-7,3,1,-15,21,11};
		selectionSorting(arr);
		System.out.println("selectionSorting " + Arrays.toString(arr));

	}
	
	public static void selectionSorting(int arr[]) {
		
		for(int i =0; i<arr.length; i++) {
			int lastIndex = arr.length-i-1;
			int maxIndex =findMaxIndex(arr, 0, lastIndex);
			swap(arr,lastIndex , maxIndex);
		}
		
	}
	private static int findMaxIndex(int arr[], int start, int end) {
		
		int maxElementIndex = 0;
		
		for(int i = start;i<=end; i++) {
			if(arr[maxElementIndex] < arr[i]) {
				maxElementIndex = i;
			}
		}
		return maxElementIndex;
	}
	
	private static void swap(int arr[], int first, int second) {
		int temp = arr[first];
		arr[first] = arr[second];
		arr[second] = temp;
	}

}
