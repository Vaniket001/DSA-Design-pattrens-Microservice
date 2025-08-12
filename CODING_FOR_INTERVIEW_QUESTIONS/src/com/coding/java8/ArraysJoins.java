package com.coding.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ArraysJoins {

	public static void main(String[] args) {

		
		String[] batsman = {"Rohit","Kohli","Pandya","Dinesh"};
		String[] bowlers = {"Jasprint","Pandya","Shami","Arshdeep","Siraj","Jadeja"};
		
		Stream<String> s1 = Arrays.stream(batsman);
		Stream<String> s2 = Arrays.stream(bowlers);
		
	   String[] fullTeam = Stream.concat(s1, s2).toArray(size-> new String[size]);
	   
	   System.out.println("fullTeam :: " + Arrays.toString(fullTeam));
	   
	   
	   // Covert List to Array   
	   List<String> team = Arrays.asList("Jasprint","Pandya","Shami","Arshdeep","Siraj","Jadeja,Rohit","Kohli");
	   String[] teamArray =  team.stream().toArray(size -> new String[size]); 
	   System.out.println("teamArray :: " + Arrays.toString(teamArray));
	   
	   // Covert Array to List
	   List<String> newList = Arrays.asList(teamArray);
	   
	   ArrayList<String> newArrayList = new ArrayList<>(Arrays.asList(teamArray));
	   
	   System.out.println("newList :: " + newList);
	   System.out.println("newArrayList :: " + newArrayList);
	}

}
