package coding.dsa.recursion.arrays;

public class SortedArray {

	public static void main(String... args) {

		int arr[] = {5,8,9,21};
		int arr1[] = {21,9,5,3};
		int arr2[] = {5,8,7,21};
		
		System.out.println("isSortedRecur :: " + isSortedRecur(arr2));
	}

	public static boolean isSortedRecur(int arr[]) {
		return isAsc(arr,0) || isDec(arr,0);
	}

	private static boolean isAsc(int arr[], int index) {

		if (index == arr.length - 1)
			return true;

		return arr[index] < arr[index + 1] && isAsc(arr, index + 1);
	}
	
	private static boolean isDec(int arr[], int index) {

		if (index == arr.length - 1)
			return true;

		return arr[index] > arr[index + 1] && isDec(arr, index + 1);
	}
}
