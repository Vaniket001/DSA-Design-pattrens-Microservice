package coding.dsa.binary.search;

public class RotatedCount {

	public static void main(String[] args) {
		
		int arr[] = {7,9,13,17,18,22,2,3,5};
		int arr1[] = {18,22,2};
		System.out.println("findPivot :: " + findPivot(arr1));
		System.out.println("countArrayRotation :: " + countArrayRotation(arr));

	}
	
	public static int countArrayRotation(int arr[]) {
		int pivot = findPivot(arr);
		return pivot + 1;
	}
	
	private static int findPivot(int arr[]) {
		
		int start =0;
		int end = arr.length-1;
		
		while(start <= end) {
			int mid = start + (end - start)/2;
			
			if(mid < end && arr[mid] > arr[mid+1]) {
				return mid;
			}else if(mid > start && arr[mid] < arr[mid-1]) {
				return mid-1;
			}else if(arr[start] <= arr[mid]) {
				start = mid + 1;
			}else {
				end = mid -1;
			}
		}
		return -1;
	}

}
