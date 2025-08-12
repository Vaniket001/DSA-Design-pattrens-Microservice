package coding.dsa.binary.search;

public class CeilingAndFloorNumber {

	public static void main(String[] args) {
		
		int arr[] = {2,3,5,9,14,16,25};
		int target = 15;
		
		System.out.println("findCeilingNumber :: " + findCeilingNumber(arr, target));
		System.out.println("findFloorNumber :: " + findFloorNumber(arr, target));
		
		 char []letters = {'c','f','j'};
		 char charTarget = 'c';
		 
		 System.out.println("nextGreatestLetter :: " + nextGreatestLetter(letters, charTarget));

	}

	// Smallest number's index greater or equal to target number.
	public static int findCeilingNumber(int arr[], int target) {
		
		if(target > arr[arr.length-1]) return -1;
		
		int start = 0;
		int end = arr.length-1;
		
		while(start <= end) {
			int mid = start + (end-start)/2;
			
			if(arr[mid] == target) return mid;
			
			if(target > arr[mid]) start = mid +1;
			else end = mid-1;
		}
		return start;
	}
	
	// Larget number's index smaller or equal to target number.
	public static int findFloorNumber(int arr[], int target) {
		
		int start = 0;
		int end = arr.length-1;
		
		while(start <= end) {
			int mid = start + (end-start)/2;
			
			if(arr[mid] == target) return mid;
			
			if(target > arr[mid]) start = mid +1;
			else end = mid-1;
		}
		return end;
	}
	
    //Leetcode- 744,Find Smallest Letter Greater Than Target
	/*
	 * You are given an array of characters letters that is sorted in non-decreasing
	 * order, and a character target. There are at least two different characters in
	 * letters.
	 * 
	 * Return the smallest character in letters that is lexicographically greater
	 * than target. If such a character does not exist, return the first character
	 * in letters.
	 */
	 public static char nextGreatestLetter(char[] letters, char target) {
		 
		 int start =0;
		 int end = letters.length-1;
		 
		 while(start <= end) {
			 int mid = start + (end-start)/2;
			 if(target >= letters[mid]) start = mid+1;
			 else end = mid-1;
		 }
		return letters[start % letters.length];
	 }
}
