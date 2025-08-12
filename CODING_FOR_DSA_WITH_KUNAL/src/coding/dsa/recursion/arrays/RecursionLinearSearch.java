package coding.dsa.recursion.arrays;

import java.util.ArrayList;
import java.util.List;

public class RecursionLinearSearch {

	public static void main(String... args) {

		int arr[] = { 5, 1, 9, 14, 7, 6, 14 };
		int target = 14;

		System.out.println("findTargetElementIndex :: " + findTargetElementIndex(arr, target, 0));

		findAllTargetElementIndex(arr, target, 0);
		System.out.println("allIndex :: " + allIndex);
		
		
		List<Integer> indexList = new ArrayList<>();
		System.out.println("findAllTargetElementIndex2 :: " + findAllTargetElementIndex2(arr, target, 0, indexList));
		
		System.out.println("findAllTargetElementIndex3 :: " + findAllTargetElementIndex3(arr, target, 0));
	}

	public static int findTargetElementIndex(int arr[], int target, int index) {

		if (index == arr.length)
			return -1;

		return arr[index] != target ? findTargetElementIndex(arr, target, index + 1) : index;
	}

	static List<Integer> allIndex = new ArrayList<>();

	public static void findAllTargetElementIndex(int arr[], int target, int index) {

		if (index == arr.length)
			return;

		if (arr[index] == target) {
			allIndex.add(index);
		}
		findAllTargetElementIndex(arr, target, index + 1);

	}
	
	public static List<Integer> findAllTargetElementIndex2(int arr[], int target, int index, List<Integer> list) {

		if (index == arr.length) {
			 return list;
		}
		
		if( arr[index] == target ) {
			list.add(index);
		}
		return findAllTargetElementIndex2(arr, target, index+1, list);
	}
	
	// 5, 1, 9, 14, 7, 6, 14 
	public static List<Integer> findAllTargetElementIndex3(int arr[], int target, int index) {

		List<Integer> list = new ArrayList<>();
		
		if (index == arr.length) {
			 return list;
		}
		
		if( arr[index] == target ) {
			list.add(index);
		}
		List<Integer> ansFromBelowCalls=  findAllTargetElementIndex3(arr, target, index+1);
		
		list.addAll(ansFromBelowCalls);
		return list;
	}
}
