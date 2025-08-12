package com.coding.questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentElement {

	public static void main(String[] args) {

//		Given a list of integers, find the most frequent element using streams.
		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 3, 3, 2, 5, 2, 2, 6, 3, 3);
		
		//Max Number
//		Optional<Integer> maxNumber = numbers.stream().max((o1,o2) -> Integer.compare(o1, o2));
//		maxNumber.ifPresent(System.out::println);
		
		//Max Number - 2nd way 
		Optional<Integer> maxNum = numbers.stream().max(Integer:: compare);
		System.out.println("maxNum :: " + maxNum.get());

		// Count of the each of the number...
//		numbers.stream()
//		.collect(Collectors.groupingBy(n->n,Collectors.counting()))
//		.forEach((k,v)->System.out.println(k + " : " + v));

		Map<Integer, Long> map = numbers.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		Long mostOcuurence =0L;
		int result = -1;
		for (Entry<Integer, Long> entry : map.entrySet()) {
			if(entry.getValue() > mostOcuurence) {
				mostOcuurence = entry.getValue();
			}
		}
		
		for(Entry<Integer, Long> entry : map.entrySet()) {
			if(entry.getValue() == mostOcuurence) {
				result = entry.getKey();
			}
		}
		
		System.out.println("result :: " + result);
		
		// 2nd way - More Concise...
		
		  if (numbers.isEmpty()) {
	            System.out.println("The list is empty. No frequent element found.");
	            return;
	        }
		  
	Optional<Entry<Integer,Long>> entry =  numbers.stream()
		  .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		  .entrySet().stream().max(Entry.comparingByValue());
	 entry.ifPresent(e -> System.out.println("Most Frequent number is :: " + e.getKey()));
	
	}

}
