package coding.dsa.recursion.sorting;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		
		int arr[] = {7,1,5,3,9,27,14,51,30,15}; 
		
		System.out.println("insertionSort :: " + Arrays.toString(insertionSort(arr, arr.length,0,0)));

	}
	
	public static int[] insertionSort(int[] arr, int r, int c, int maxIndex) {
		
		if(r == 0) {
			return arr;
		}
		
		if(r > c) {
			if(arr[c] > arr[maxIndex]) {
				return insertionSort(arr,r,c+1,c);
			}else {
				return insertionSort(arr,r,c+1,maxIndex);
			}
		}else {
			int temp = arr[maxIndex];
			arr[maxIndex] = arr[r-1];
			arr[r-1] = temp;
			return insertionSort(arr,r-1,0,0);
		}
	}

}
