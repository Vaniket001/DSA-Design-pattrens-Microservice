package coding.dsa.binary.search;

public class InfiniteArray {

	public static void main(String[] args) {
		
		int arr[] = {3,7,10,15,20,25,35,45,57,60,70,80,90,91,92,93,94,95,96,97,98,99,100,103,105,107,108,109,110};
		int target = 45;
		
		System.out.println("Binary Sarch in infinite Array - result:: " + result(arr,target));

	}
	
	public static int result(int arr[], int target) {
		int start = 0;
		int end = 1;
		while(target > arr[end]) {
			int newStart = end + 1;
			end = end + (end - start + 1)*2;
			start = newStart;
		}
		return binarySearch(arr,target,start,end);
	}
	
	private static int binarySearch(int arr[], int target, int start, int end) {
		
		while(start <= end) {
			int mid = start + (end - start)/2;
			if(target == arr[mid]) return mid;
			
			if(target > arr[mid]) start = mid + 1;
			else end = mid - 1;
		}
		return -1;
	}

}
