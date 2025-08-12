package coding.dsa.miscellaneous;

import java.util.ArrayList;
import java.util.List;

public class MissingNumber {

	public static void main(String[] args) {

		int arr[] = {5,6,0,2,4,1};
		
		System.out.println("findMissingNumber " + findMissingNumber(arr));
		
		int arr1[] = {4,3,2,7,8,2,3,1};
		
		// Google asked question. numbers between 1 to n
		System.out.println("findAllMissingNumbers :: " + findAllMissingNumbers(arr1));

	}
 
	// Using the concept of cyclic sorting
	public static int findMissingNumber(int arr[]) {
		
		int i =0;
		while(i< arr.length) {
			
			int correctIndex = arr[i];
			if(arr[i] < arr.length && arr[i] != arr[correctIndex]) {
				swap(arr, i, correctIndex);
			}else {
				i++;
			}
		}
		for(int j = 0; j<arr.length;j++) {
			if(arr[j] != j) {
				return j;
			}
		}
		return arr.length;		
	}
	
	private static void swap(int arr[], int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
	}
	
	// Google asked question. numbers between 1 to n
	public static List<Integer> findAllMissingNumbers(int arr[]){
		
		int i = 0;
		while(i < arr.length) {
			int correctIndex = arr[i]-1;
			if(arr[i] != arr[correctIndex]) {
				swap(arr, i, correctIndex);
			}else {
				i++;
			}
		}
		
		List<Integer> ans = new ArrayList<>();
		for(int index =0; index <arr.length;index++) {
			if(arr[index] != index +1) {
				ans.add(index+1);
			}
		}
		return ans;
	}
	
}
