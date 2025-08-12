package com.coding.stream.nonterminal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Terminal Operations
// forEach(), toArray(), reduce(), collect(), count(), anyMatch(), allMatch(), nonMatch(), findFirst(), findAny() ...
public class NonTerminalOperationTest {

	public static void main(String[] args) {
		
		//reduce()
		List<String> stringList = Arrays.asList("1","2","3","A","B","C","D");
		Optional<String> reduceVal = stringList.stream().reduce((val,combineVal)-> val + combineVal);
		System.out.println(reduceVal.get());
		
		List<Integer> integerList1 = Arrays.asList(5,10,50,20,35,40,30);
		Optional<Integer> addInteger = integerList1.stream().reduce((a,b)->a+b);
		System.out.println("Total Sum :: " + addInteger.get());
		
		//toArray()
		Object[] stringArray1 = stringList.stream().toArray();
		String[] stringArray2 = stringList.stream().toArray(String[] :: new);
		String[] stringArray3 = stringList.stream().toArray(size->new String[stringList.size()]);
		System.out.println(Arrays.toString(stringArray1));
		System.out.println(Arrays.toString(stringArray2));
		System.out.println(Arrays.toString(stringArray3));
		
		// Conversion of Array to List
		String[] strArray = {"One", "Two", "Three"};
		int[] intArray = {5,20,25,10};
		
		List<String> strList1 = Arrays.stream(strArray).collect(Collectors.toList()); 
		List<String> strList2 = Arrays.asList(strArray);
		List<String> strList3 = new ArrayList<>(Arrays.asList(strArray));
		System.out.println("strList1 :: " + strList1);
		System.out.println("strList2 :: " + strList2);
		System.out.println("strList3 :: " + strList3);
		
		List<Integer> intList1 = Arrays.stream(intArray).boxed().collect(Collectors.toList());
		System.out.println("intList1 :: " + intList1);
		
		
		
		Set<String> fruites = new HashSet<>();
		fruites.add("One Apple");
		fruites.add("Two Bananas");
		fruites.add("One Orange");
		fruites.add("Three Mangoes");
		fruites.add("Two Guavas");
		
		// anyMatch()
		boolean anyMatchWithOne =fruites.stream().anyMatch(fruit -> fruit.startsWith("One"));
		System.out.println("anyMatchWithOne :: " + anyMatchWithOne);
		
		// allMatch()
		boolean allMatchWithOne = fruites.stream().allMatch(fruit -> fruit.startsWith("One"));
		System.out.println("allMatchWithOne :: " + allMatchWithOne);

		// allMatch()
		boolean noneMatchWithOne = fruites.stream().noneMatch(fruit -> fruit.startsWith("One1"));
		System.out.println("noneMatchWithOne :: " + noneMatchWithOne);
		
		
		List<String> listOfElements = Arrays.asList("Zero","One","Two","Three");
//		List<String> listOfElements = new ArrayList<>();
		
		//findAny()
		Optional<String> findAnyEle = listOfElements.stream().findAny();
		System.out.println("findAnyEle :: " + findAnyEle.get());

		//findFirst()
		Optional<String> findFirstEle = listOfElements.stream().findAny();
		System.out.println("findFirstEle :: " + findFirstEle.get());
		
		//Concat
		List<String> nums= Arrays.asList("1","2","3");
		List<String> engNums= Arrays.asList("One","Two","Three");
		
		Stream<String> stream1 = nums.stream();
		Stream<String> stream2 = engNums.stream();
		
		List<String> concatList = Stream.concat(stream1, stream2).collect(Collectors.toList());
		System.out.println(concatList);
		
//		System.out.println(Stream.concat(stream2, stream1).collect(Collectors.toList()));
	}

}
