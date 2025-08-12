package com.coding.java8;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Average {

	public static void main(String[] args) {
		
		int arr[] = {15,5,20,25,10,30,25,50,100,5};
		
		OptionalDouble avg = Arrays.stream(arr).average();
		
		System.out.println("avg :: " + avg.getAsDouble());
		
		List<Integer> list = Arrays.asList(15,5,20,25,10,30,25,50,100,5);
		
		Double avgList = list.stream().collect(Collectors.averagingDouble(n->n));
		System.out.println("avgList :: " + avgList);
	}

}
