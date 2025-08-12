package com.coding.interview;

import java.util.Random;

public class GenerateRandomNumber {

	public static void main(String[] args) {
		
//		Random  r = new Random();
//		r.ints(5,0,100).forEach(System.out::println);
		
		//java 8
		new Random().ints(5,0,100).forEach(System.out::println);
		System.out.println("----------------");
		// java 7
		for(int i=0;i<5;i++) {
//			System.out.println(new Random().nextInt());
			System.out.println(new Random().nextInt(100));
			
			//Using Math util class
			System.out.println(Math.random());
		}
		
		

	}

}
