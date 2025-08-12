package coding.dsa.binary.search;

public class MountainArray {

	public static void main(String[] args) {
		
		int arr[] = {3,5,8,12,13,15,17,21,8,5,4,2};
		
		System.out.println("findPickIndexOfMountainArray :: " + findPickIndexOfMountainArray(arr));
	}
	
	public static int findPickIndexOfMountainArray(int arr[]) {
		
		int start = 0;
		int end = arr.length-1;
		while(start < end) {
			
			int mid = start + (end - start)/2;
			if(arr[mid+1] > arr[mid]) {
				start = mid + 1;
			}else {
				end = mid;
			}
		}
		return start;
	}

}
