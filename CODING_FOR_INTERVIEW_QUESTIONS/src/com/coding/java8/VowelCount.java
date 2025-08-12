package com.coding.java8;


public class VowelCount {

	public static void main(String[] args) {
		
        String input = "Hello World, Java Eight Streams!";
        
        String vowels = "AEIOUaeiou";
        
     Long vowelsCount = input.chars().filter(ch->vowels.indexOf(ch) != -1).count(); 
     System.out.println("vowelsCount :: " + vowelsCount);

	}

}
