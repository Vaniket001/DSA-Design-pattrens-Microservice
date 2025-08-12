package com.project;

import java.util.Arrays;
import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Test1 {

	public static void main(String[] args) {
		
		int[] arr = {9};
		System.out.println("minimumDifference :: " + minimumDifference(arr, 1));
		
		new ConsumerClass().accept("Success");
		
		Predicate<String> p = (str)-> str.length() > 5;
		System.out.println(p.test("Anik"));
		
//		CPredicate<String> cp = (str) -> str.length() > 5;
//		System.out.println(cp.test("Aniket"));
		
		Function<String,Integer> f = (str) -> str.length();
		
		System.out.println(f.apply("Aniket"));
		
		Function<String,String> f1 = (str) -> str.toUpperCase();
		System.out.println(f1.apply("Aniket"));
		
		Consumer<String> c = (str) -> System.out.println(str);
		c.accept("Mukesh");
		
		Supplier<Date> s = () -> new Date();
		System.out.println(s.get());
	}
	
	 public static int minimumDifference(int[] nums, int k) {
	        Arrays.sort(nums);
	        int ans  = Integer.MAX_VALUE;
	        int i = 0;
	        int j = i + k -1;
	        while(j < nums.length){
	            if(nums[j] - nums[i] < ans){
	                ans = nums[j] - nums[i];
	            }
	            i++; j++;
	        }
	        return ans;
	    }

}


