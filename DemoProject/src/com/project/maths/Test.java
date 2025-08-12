package com.project.maths;

import java.util.Arrays;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		List<Character> list = Arrays.asList('g','c','a','b','z','c','d');
		list.sort((a,b) -> b - a);
		System.out.println(list);
		
		int[] arr = {1,2,3,12};
		System.out.println("minimumCost :: " + minimumCost(arr));

	}
	
	public static int minimumCost(int[] nums) {
	      int min =  Integer.MAX_VALUE;
	      int smin = Integer.MAX_VALUE;
	      for(int i = 1; i < nums.length; i++){
	        if(nums[i] <= min){
	          smin = min;
	          min = nums[i];
	        }else if(smin > nums[i]) {
	        	smin = nums[i];
	        }
	      }
	      return nums[0] + min + smin;
	    }

}
