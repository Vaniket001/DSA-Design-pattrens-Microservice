package coding.dsa.binary.search;

public class RotatedBinarySearch {

	public static void main(String[] args) {
		
		int arr[] = {7,9,13,17,18,22,2,3,5};
		int target =18;
		System.out.println("findPivot :: " + findPivot(arr)); 
		System.out.println("binarySearchInRotatedArray:: " + binarySearchInRotatedArray(arr, target));
	}
	
	public static int binarySearchInRotatedArray(int arr[], int target) {
		
		int pivotIndex = findPivot(arr);
		
		if(pivotIndex == -1) {
			return binarySearch(arr,target,0, arr.length-1);
		}
		
		if(target >= arr[0]) {
			return binarySearch(arr, target, 0, pivotIndex);
		}
		return binarySearch(arr, target, pivotIndex+1, arr.length-1);
	}
	
	private static int findPivot(int arr[]) {
		
		int start = 0;
		int end = arr.length -1;
		
		while(start <= end) {
			int mid = start + (end - start)/2;
			if(mid < end && arr[mid] > arr[mid+1]) {
				return mid;
			}
			if(mid > start && arr[mid] < arr[mid-1]) {
				return mid-1;				
			}
			
			if(arr[mid] <= arr[start]) {
				end = mid-1;
			}else {
				start = mid +1;
			}
		}
		return -1;
		
	}
	
	private static int binarySearch(int arr[], int target, int start, int end) {
		
		while(start <= end) {
			int mid = start + (end - start)/2;
			if(arr[mid] == target) {
				return mid;
			}
			
			if(target > arr[mid]) {
				start = mid +1;
			}else {
				end = mid -1;
			}
		}
		return -1;
	}

}
