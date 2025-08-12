package coding.dsa.recursion.sorting;

import java.util.Arrays;

public class BubbleSort {
	
	public static void main(String[] args) {
		
		int arr[] = {7,1,5,3,9,27,14,51,30,15};
		System.out.println("bubbleSort :: " + Arrays.toString(bubbleSort(arr,arr.length-1,0)));
	}

	public static int[] bubbleSort(int[] arr, int r, int c) {
		
		if(r == 0) {
			return arr;
		}
		
		if(c < r) {
			if(arr[c] > arr[c+1]) {
				//swap
				int temp = arr[c];	
				arr[c] = arr[c+1];
				arr[c+1] = temp;
			}
			return bubbleSort(arr,r,c+1);
		}
		else {
			return bubbleSort(arr,r-1,0);
		}
	}
}
