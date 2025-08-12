package com.project.recurssion;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class SetDemo {

	public static void main(String[] args) {
		
//		List<Integer> list = Arrays.asList(1,12,16,5,18,20,4,50);
//		int k =3;
//		System.out.println("minAbsoluteDifference :: " + minAbsoluteDifference(list, k));
		
		int[] arr = {0,1,0}; int m = 2;
		
		System.out.println("isAttack :: " + isAttack(arr, m));
	}
	public static int minAbsoluteDifference(List<Integer> nums, int x) {
	      int ans = Integer.MAX_VALUE;
	      TreeSet<Integer> ts = new TreeSet<>();
	      for(int i = x; i < nums.size(); i++){
	        ts.add(nums.get(i - x));
	        Integer ceil = ts.ceiling(nums.get(i));
	        if(ceil != null){
	          ans = Math.min(ans, Math.abs(nums.get(i) - ceil));
	        }
	        Integer floor = ts.floor(nums.get(i));
	        if(floor != null){
	          ans = Math.min(ans, Math.abs(nums.get(i) - floor));
	        }
	      }
	      return ans;
	   }
	public static boolean isAttack(int[] arr, int k) {
		if(arr.length < k) {
			return false;
		}
		Map<Integer, Integer> hm = new HashMap<>();
		for(int num : arr) {
			hm.put(num, hm.getOrDefault(num, 0) + 1);
		}
		for(int i = 0; i < arr.length/k + 1; i++) {
			if(!hm.containsKey(i)) return true; // 2 3 1 5 6 7
			if(hm.get(i) < k) {
				return false;
			}
		}
		return true;
		
	}
 // {4, -1, 1 ,7 ,12, 16}
 // {4, 1, 2, 7, 1, 6}
// {-4, -1, 2 ,-7,1,-6}	
}
