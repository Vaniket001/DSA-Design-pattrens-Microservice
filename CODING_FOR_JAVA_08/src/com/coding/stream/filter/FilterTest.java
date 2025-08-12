package com.coding.stream.filter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterTest {
	
	public static void main(String ...args) {
		
		List<Integer> nums = Arrays.asList(15,40,20,55,100,80,65,120,30);
		List<Integer> evenNums = nums.stream().filter(n-> n%2 == 0).collect(Collectors.toList());
		
//		evenNums.forEach((n) -> System.out.print(n + ", "));
		
		evenNums.forEach(System.out :: println);
	}
	
	
}
