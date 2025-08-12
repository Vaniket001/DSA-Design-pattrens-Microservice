package coding.dsa.miscellaneous;

import java.util.Arrays;

public class MergeArray {

	public static void main(String[] args) {
		
		int arr1[] = {5,9,15,19,27,35};
		int arr2[] = {4,5,9,18,20,25,29,30,31};
		
		System.out.println("mergerTwoSortedArrays :: " + Arrays.toString(mergerTwoSortedArrays(arr1,arr2)));

	}
	
	public static int[] mergerTwoSortedArrays(int[] arr1, int[] arr2) {
		
		int mergedArray[] = new int[arr1.length + arr2.length];
		int i = 0;
		int j = 0;
		int k =0;
		while(i<arr1.length && j< arr2.length) {
			
			if(arr1[i] <= arr2[j]) {
				mergedArray[k] = arr1[i];
				i++;
			}else {
				mergedArray[k] = arr2[j];
				j++;
			}
			k++;
		}
		while(i< arr1.length) {
			mergedArray[k] = arr1[i];
			i++;k++;
		}
		while(j < arr2.length) {
			mergedArray[k] = arr2[j];
			j++;k++;
		}
		
		return mergedArray;
	}

}
