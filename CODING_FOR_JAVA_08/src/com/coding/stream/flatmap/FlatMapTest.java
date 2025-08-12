package com.coding.stream.flatmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.naming.spi.DirStateFactory.Result;

public class FlatMapTest {

	public static void main(String[] args) {
		
		// map 
		List<Integer> list = Arrays.asList(5,10,15,20,25,30);
		List<Integer> mapList = list.stream().map(n-> n + 10).collect(Collectors.toList());
		System.out.println(mapList);
		
		// flatMap
		List<Integer> list1 = Arrays.asList(5,10);
		List<Integer> list2 = Arrays.asList(15,20);
		List<Integer> list3 = Arrays.asList(25,30);
		List<List<Integer>> finalList = Arrays.asList(list1,list2,list3);
		
//		finalList.stream().flatMap(b->b.stream()).forEach(System.out::println);
		
		// using map which is complex
//		List<Stream<Integer>> finalListMap=finalList.stream().map(obj ->{
//			return obj.stream().map(n->n+10);
//		}).collect(Collectors.toList());
//		for(Stream<Integer> obj :finalListMap) {
//			obj.forEach(System.out :: println);
//		}
		
		List<Integer> finalListFlatMap = finalList.stream().flatMap(obj -> obj.stream().map(n->n+10)).collect(Collectors.toList());
		System.out.println(finalListFlatMap);
		
		List<List<Integer>> finalListMap =finalList.stream().map(listObj -> {
			List<Integer> result = new ArrayList<>();
			for(Integer num : listObj) {
				result.add(num+10);
			}
			return result;
		}).collect(Collectors.toList());
		
		finalListMap.forEach(n->System.out.print(n + " "));
	}

}
