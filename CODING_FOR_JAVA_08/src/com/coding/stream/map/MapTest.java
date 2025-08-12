package com.coding.stream.map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapTest {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Aniket","Vikash","Piyush","Suman","Golu","Molu","Avinash","Priyanka");
		
		List<String> upperNames= names.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());
		upperNames.forEach(System.out :: println);
	}

}
