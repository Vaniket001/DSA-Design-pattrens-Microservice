package com.coding.stream.terminal;

import java.util.Arrays;

import java.util.List;
import java.util.stream.Collectors;
// Others Terminal Operations...
// distinct() , count() , limit() & skip() ...
public class TerminalOperationTest {

	public static void main(String[] args) {
		
		List<String> vehicleList = Arrays.asList("Bus","Bus","Car","Bus","Bycycle","Bike","Car","Bike");
		
		// forEach();// It is terminal operation
//		vehicleList.forEach(System.out::println); 
		vehicleList.forEach(n -> System.out.print(n + " "));
		
		// distinct();
		List<String> distinctVehicle = vehicleList.stream().distinct().collect(Collectors.toList());
		System.out.println("\ndistinctVehicle :: "+distinctVehicle);
		
		//count();
		long distinctCount = vehicleList.stream().distinct().count();// terminal 
		System.out.println("distinctCount :: " + distinctCount);
		
		//limit()
		List<String> vehicleLimit = vehicleList.stream().limit(5).collect(Collectors.toList());
		System.out.println("vehicleLimit :: "+vehicleLimit);
		
		// skip()
		List<String> vehicleSkip = vehicleList.stream().skip(5).collect(Collectors.toList());
		System.out.println("vehicleSkip :: "+vehicleSkip);
	}

}
