package coding.dsa.recursion.concepts;

import java.util.Arrays;

public class Patterns {

	public static void main(String[] args) {

//		traingle(7, 0);
		traingle2(7, 0);
		
		int arr[] = {7,1,5,3,9,27,14,51,30,15};
		System.out.println("\nbubbleSort :: " + Arrays.toString(bubbleSort(arr,arr.length-1,0)));
	}

	public static void traingle(int row, int col) {

		if (row == 0) {
			return;
		}
		if (col < row) {
			System.out.print("* ");
			traingle(row, col + 1);
		} else {
			System.out.println();
			traingle(row - 1, 0);
		}

	}

	public static void traingle2(int row, int col) {

		if (row == 0) {
			return;
		}
		if (col < row) {
			traingle2(row, col + 1);
			System.out.print("* ");
		} else {
			traingle2(row - 1, 0);
			System.out.println(); 
		}

	}
	
	// Same Printing concept will be use for sorting an array via BubbleSort	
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
