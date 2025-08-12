package com.project.recurssion;

import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {

		int[] arr = {2,5,1,7,4,6,5,3,5,9};
		List<Integer> list = new ArrayList<>();
		System.out.println(list);
		findTargetAllIndex(arr, list, 0, 5);
		System.out.println(list);
	}
	
	private static List<Integer> findTargetAllIndex(int[] arr, List<Integer> list, int index, int target){
		if(index == arr.length) {
			return list;
		}
		if(arr[index] == target) list.add(index);
		return findTargetAllIndex(arr, list, index + 1, target);
	}

}
