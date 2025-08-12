package com.project.backtraking;

import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {

		int[] nums = {5,5,5,7,5,8};
//		System.out.println("findSubsequences :: " + findSubsequences(nums));
		int count = 0;
		System.out.println("count :: " + count(nums, 0, count));
		System.out.println(count);
	}

	public static List<List<Integer>> findSubsequences(int[] nums) {
		List<List<Integer>> ans = new ArrayList<>();
		for (int i = 0; i < nums.length - 1; i++) {
			List<Integer> list = new ArrayList<>();
			list.add(nums[i]);
			for (int j = i + 1; j < nums.length; j++) {
				list.add(nums[j]);
				ans.add(list);
			}
		}
		return ans;
	}
	
	public static int count(int[] arr, int i, int count) {
		if(i >= arr.length) return count;
		if(arr[i] == 5) {
			count++;
		}
		count = count(arr, i + 1, count);
		return count;
	}

}
