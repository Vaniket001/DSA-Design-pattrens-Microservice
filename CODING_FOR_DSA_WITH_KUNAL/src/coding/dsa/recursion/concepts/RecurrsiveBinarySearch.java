package coding.dsa.recursion.concepts;

public class RecurrsiveBinarySearch {

	public static void main(String[] args) {
		
		int arr[] = {-5,-2,1,5,7,13,25,75};
		int target = 25;
		System.out.println("binarySearch :: " + binarySearch(arr, target, 0 , arr.length-1));

	}
	
	public static int binarySearch(int arr[], int target, int start, int end) {
		
		if(start> end) {
			return -1;
		}
		int mid = start + (end - start)/2;
		
		if(arr[mid] == target) {
			return mid;
		}
		
		if(target < arr[mid]) {
			return binarySearch(arr, target, start, mid-1);
		}
			
		return binarySearch(arr, target, mid+1, end);
	}

}
