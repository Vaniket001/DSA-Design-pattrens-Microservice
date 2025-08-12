package coding.dsa.linear.search;

import java.util.Arrays;

public class LinearSearch {
	
	public static void main(String args []) {
		
		int arr[] = {6,1,9,-35,23,-95,-7,54,9};
		int target = 9;
		System.out.println("isPresent :: " + isPresent(arr, target));
		
		System.out.println("isPresentInRange :: " + isPresentInRange(arr, target, 3,7));
		
		String name = "Aniket";
		
		System.out.println(Arrays.toString(name.toCharArray()));
		System.out.println("isCharPresent :: " + isCharPresent(name, 'i'));
		
		int arr2[][] = {{5,3,9}, {4,9,1},{7,8},{35,1,88,55,34}};
		
		System.out.println("isPresentIn2DArray :: " + isPresentIn2DArray(arr2,9));
	}
	
	public static boolean isPresent(int arr[], int target) {
		
		for(int i = 0; i<arr.length;i++) {
			if(arr[i] == target) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean isPresentInRange(int arr[], int target, int start, int end) {

		for (int i = start; i <= end; i++) {
			if (arr[i] == target) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean isCharPresent(String str, char targetChar) {

		if (str.length() == 0) {
			return false;
		}

		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == targetChar) {
				return true;
			}
		}
		return false;

	}
	
	public static boolean isPresentIn2DArray(int arr [][], int target) {
		for(int i= 0; i<arr.length; i++) {
			for (int j=0; j<arr[i].length;j++) {
				if(arr[i][j] == target) {
					return true;
				}
			}
		}
		return false;
		
	}
	
}


