package coding.dsa.miscellaneous;

public class FirstMissingPositive {

	public static void main(String[] args) {
		
		int arr[] = {1,2,0};
		int arr1[] = {3,4,-1,1};
		
		System.out.println("findFirstPositiveMissingNum :: " + findFirstPositiveMissingNum(arr1));

	}
	
	// Leetcode Hard code...
	public static int findFirstPositiveMissingNum(int arr[]) {
		
		int i = 0;
		while( i < arr.length) {
			int correctIndex = arr[i] -1;
			if(arr[i] > 0 && arr[i] <= arr.length && arr[i] != arr[correctIndex]) {
				swap(arr, i, correctIndex);
			}else {
				i++;
			}
		}
		
		for(int j = 0; j<arr.length ; j++) {
			if(arr[j] != j +1) {
				return j+1;
			}
		}
		
		return arr.length +1;
	}
	
	private static void swap(int arr[], int first, int second) {
		int temp = arr[first];
		arr[first] = arr[second];
		arr[second] = temp;
	}

}
