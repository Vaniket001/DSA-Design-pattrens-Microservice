package coding.dsa.binary.search;

import java.util.Arrays;

public class FirstAndLastIndex {

	public static void main(String[] args) {
		
		int arr[] = {2,5,7,7,7,7,7,8,19,25};
		int target = 7;
		
		System.out.println("searchRange :: " +Arrays.toString(searchRange(arr, target)));

	}
	
	public static int [] searchRange(int arr[], int target) {
		int ans[] = {-1,-1};
		ans[0] = search(arr,target,true);
		if(arr[0] != -1) {
			ans[1] = search(arr,target,false);			
		}
		return ans;
	}

	private static int search(int arr[], int target, boolean isFindStartIndex) {
		int ans= -1;
		
		int start = 0;
		int end = arr.length-1;
		while(start<=end) {
			
			int mid = start + (end - start)/2;
			if(target > arr[mid]) {
				start = mid+1;
			}else if(target < arr[mid]) {
				end = mid-1;
			}else {
				ans = mid;
				if(isFindStartIndex) end = mid -1;
				else start = mid+1;
				
			}
		}
		return ans;
		
	}
}
