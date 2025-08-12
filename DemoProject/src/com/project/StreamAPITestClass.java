package com.project;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamAPITestClass {

	public static void main(String[] args) {

		List<String> list = Arrays.asList("Aniket","Mukesh" ,"Rajendra","Devendra");
		
		list = list.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
		
		
		
		
		Function<String, Integer> f = (str) -> str.length();
//		f.apply("Aniket");
		
		List<Integer> lengthOfString = list.stream().map(f).collect(Collectors.toList());
		System.out.println(lengthOfString);
		
		List<String> filterData = list.stream().filter(e-> e.length()> 6).map(e->e.toUpperCase()).collect(Collectors.toList());
		System.out.println(filterData);
	}

}
