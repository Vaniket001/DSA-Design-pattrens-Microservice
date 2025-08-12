package com.project;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Test2 {

	static List<List<Integer>> ans = new ArrayList<>();
	static int cnt = 0;

	public static void main(String[] args) {

//		int[] arr = { 2, 2, 4 };
//		subset(arr, 0, new ArrayList<>());
//		solve1(arr, 0, new ArrayList<>(), ans);
//		System.out.println(ans);

//		System.out.println("removeA :: " + removeA("bacaazx", 0, ""));
//		System.out.println("removeA2 :: " + removeA2("bacaazx", ""));
		
//		System.out.println("test :: " + test("abc", ""));
//		System.out.println("test1 :: " + test1("abc", "", 0));
		
//		int nums[] = {1, 2, 3};
//		System.out.println("findSubset :: " + findSubset(nums, 0, new ArrayList<>()));
//		findSubset1(nums, 0, new ArrayList<>());
//		System.out.println("<<<<<<<<<<<>>>>>>>>>>>");
//		findSubsequnce("123", 0, "");
		
		System.out.println("printParenthesis :: " + printParenthesis(3));
	}

	private static void subset(int[] arr, int index, List<Integer> list) {
		if (index == arr.length) {
			return;
		}
		ans.add(list);
		subset(arr, index + 1, new ArrayList<>(list));
		list.add(arr[index]);
		subset(arr, index + 1, new ArrayList<>(list));
	}

	private static void solve(int[] nums, int index, List<Integer> list, List<List<Integer>> ans) {
		if (index >= nums.length) {
			ans.add(new ArrayList<>(list));
			return;
		}

		solve(nums, index + 1, list, ans);
		if (list.isEmpty() || list.get(list.size() - 1) <= nums[index]) {
			list.add(nums[index]);
			solve(nums, index + 1, list, ans);
			list.remove(list.size() - 1);
		}
	}

	private static void solve1(int[] nums, int index, List<Integer> list, List<List<Integer>> ans) {

		if (index >= nums.length) {// 2 2 4
			if (list.size() >= 2) {
				ans.add(new ArrayList<>(list));
			}
			return;
		}

		if (list.isEmpty() || nums[index] >= list.get(list.size() - 1)) {
			list.add(nums[index]);
			solve1(nums, index + 1, list, ans);
			list.remove(list.size() - 1);
		}

		if (index > 0 && !list.isEmpty() && nums[index] == nums[index - 1]) {
			return;
		}
		solve1(nums, index + 1, list, ans);

	}

	private static String removeA(String str, int index, String ans) {

		if (index == str.length())
			return ans;

		if (str.charAt(index) == 'a') {
			return removeA(str, index + 1, ans);
		}

		return removeA(str, index + 1, ans + str.charAt(index));
	}

	private static String removeA2(String str, String ans) {

		if (str.length() < 1)
			return ans;

		if (str.charAt(0) == 'a') {
			return removeA2(str.substring(1), ans);
		}

		return removeA2(str.substring(1), ans + str.charAt(0));
	}
	
	private static List<String> test(String str, String ans) {
		List<String> list = new ArrayList<>();
		if (str.length() < 1) {
			if(!ans.isEmpty()) {
				list.add(ans);				
			}
			return list;			
		}
		list.addAll(test(str.substring(1), ans + str.charAt(0)));
		list.addAll(test(str.substring(1), ans));
		return list;
	}
	
	private static List<String> test1(String str, String ans, int index) {
		List<String> list = new ArrayList<>();
		if (index == str.length()) {
			if(!ans.isEmpty()) {
				list.add(ans);				
			}
			return list;			
		}
		list.addAll(test1(str, ans + str.charAt(index), index + 1));
		list.addAll(test1(str, ans, index + 1));
		return list;
	}
	
	private static List<List<Integer>> findSubset(int[] nums, int index, List<Integer> list) {
		List<List<Integer>> ans = new ArrayList<>();
		if (index >= nums.length) {
			ans.add(new ArrayList<>(list));
			return ans;
		}

	    ans.addAll(findSubset(nums, index + 1, list));
		list.add(nums[index]);
		ans.addAll(findSubset(nums, index + 1, list));
		list.remove(list.size() - 1);
		return ans;
	}
	
	private static void findSubset1(int[] nums, int index, List<Integer> list) {
		if (index >= nums.length) {// 1 2 3
			System.out.println(list);
			return ;
		}
		findSubset1(nums, index + 1, list);
		list.add(nums[index]);
		findSubset1(nums, index + 1, list);
		list.remove(list.size() - 1);
	}
	
	private static void findSubsequnce(String str, int index, String ans) {
		if (index >= str.length()) {
			System.out.println(ans);
			return ;
		}
		findSubsequnce(str, index + 1, ans);
		ans += str.charAt(index);
		findSubsequnce(str, index + 1, ans);

	}
	
	public static int printParenthesis(int n) {
	     solve(n, n, 0);
	     return cnt;
	  }
	private static void solve(int open, int close, int balance){

	    if(open  + close == 0){
	      cnt ++;
	      return;
	    }
	    
	    if(open > 0){
	     solve(open - 1, close, balance + 1);
	    }
	    if(close > 0 && balance > 0){
	     solve(open, close - 1, balance - 1);
	    }
	  }
}
