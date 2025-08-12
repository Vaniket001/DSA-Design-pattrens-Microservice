package coding.dsa.miscellaneous;

import java.util.ArrayList;
import java.util.List;

public class DuplicateNumber {

	public static void main(String[] args) {
		
		int arr[] = {1,3,4,2,5,3};
		System.out.println("findDuplicateNumber :: " + findDuplicateNumber(arr));
		
		int arr1[] = {4,3,2,7,8,2,3,1};
		
		System.out.println("findAllDuplicateNumbers :: " + findAllDuplicateNumbers(arr1));

	}

	// Amazon asked question. Number from 1 to n
	public static int findDuplicateNumber(int arr[]) {
		
		int i =0;
		while(i < arr.length) {
			int correctIndex = arr[i] -1;
			if(arr[i] != arr[correctIndex]) {
				swap(arr,i, correctIndex);
			}else {
				i++;
			}
		}
		
		for(int j=0;j<arr.length;j++) {
			if(arr[j] != j+1) {
				return arr[j];
			}
		}
		return -1;
	}
	
	// Amazon asked question. Number from 1 to n
	public static List<Integer> findAllDuplicateNumbers(int arr[]) {
		
		int i  =0;
		while(i < arr.length) {
			int correctIndex = arr[i] -1;
			
			if(arr[i] != arr[correctIndex]) {
				swap(arr, i, correctIndex);
			}else {
				i++;
			}
		}
		
		List<Integer> list = new ArrayList<>();
		for(int j =0; j<arr.length;j++) {
			if(arr[j] != j+1) {
				list.add(arr[j]);
			}
		}
		
		return list;
	}
	
	private static void swap(int arr[], int first, int second) {
		int temp = arr[first];
		arr[first] = arr[second];
		arr[second] = temp;
	}
}
