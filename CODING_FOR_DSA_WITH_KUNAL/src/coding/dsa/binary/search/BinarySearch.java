package coding.dsa.binary.search;

import java.util.Arrays;

public class BinarySearch {

	public static void main(String[] args) {
		
		int arr[] = {-9,-4,0,5,36,67,69,77,82,95};
		int target = 77;
		
		System.out.println("binarySerch :: " + Arrays.toString(binarySerch(arr,target)));

	}
	
	public static int[] binarySerch(int arr[], int target) {
		
		int start =0;
		int end = arr.length -1;
		
		while(start <= end) {
			
			int mid = start + (end-start)/2;
			if(arr[mid] == target) return new int[] {mid, arr[mid]};
			
			if(target < arr[mid]) end = mid -1;
			else start = mid +1;

		}
		return new int[] {-1,-1};
	}

}
