package coding.dsa.sorting;

import java.util.Arrays;

public class CyclicSort {

	public static void main(String[] args) {
	
		int arr[] = {3,2,5,4,1};
		cyclicSorting(arr);
		System.out.println("cyclicSorting :: " + Arrays.toString(arr));

	}

	// If numbers are from 1 to n , then can be appied cyclic sort
	public static void cyclicSorting(int arr[]) {
		
		int i =0;
		while(i<arr.length) {
			
			int correctIndex = arr[i] -1;
			if(arr[i] != arr[correctIndex]) {
				swap(arr, i, correctIndex);
			}else {
				i++;
			}
		}
		
	}
	
	private static void swap(int arr[], int first, int second) {
		
		int temp = arr[first];
		arr[first] = arr[second];
		arr[second] = temp;
	}
}
