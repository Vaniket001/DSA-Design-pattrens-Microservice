package coding.dsa.linear.search;

import java.util.Arrays;

public class MinMaxNumber {

	public static void main(String[] args) {
	
		int arr[] = {7,5,-1,3,-9,6,-9,-3};
		System.out.println("findMinAndSecondMinNumber :: " + Arrays.toString(findMinAndSecondMinNumber(arr)));
		
	}
	
	public static int [] findMinAndSecondMinNumber(int[] arr) {
		
		int min = Integer.MAX_VALUE;
		int secondMin= min;
		
		for(int i=0; i <arr.length;i++) {
			if(arr[i] < min) {
				secondMin = min;
				min = arr[i];
			}else if(arr[i]< secondMin && arr[i] != min) {
					secondMin = arr[i];
				}
			
		}
		
		return new int [] {min,secondMin};	
	}

}
