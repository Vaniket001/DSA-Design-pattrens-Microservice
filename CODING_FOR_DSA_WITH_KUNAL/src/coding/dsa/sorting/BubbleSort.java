package coding.dsa.sorting;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		
		int arr[] = {9,15,0,5,8,7,3,1,15,21,11};
		
		bubbleSorting(arr);
		System.out.println("bubbleSorting :: " + Arrays.toString(arr));

	}

	public static void bubbleSorting(int arr[]) {
		
		for(int i=0; i<arr.length-1; i++) {
			boolean isSwaped = false;
			for(int j=1; j<arr.length-i;j++) {
				if(arr[j]<arr[j-1]) {
					int temp = arr[j];
					arr[j] = arr[j-1];
					arr[j-1] = temp;
					isSwaped = true;
				}
			}
			if(!isSwaped) break;
		}
	}
}
