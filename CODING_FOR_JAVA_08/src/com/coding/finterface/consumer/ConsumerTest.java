package com.coding.finterface.consumer;

import java.util.function.Consumer;

public class ConsumerTest {

	public static void main(String[] args) {

		Consumer<Integer> printNum = num -> System.out.println(num);
		printNum.accept(15);
		
		Consumer<String> print = str -> System.out.println(str);
		print.accept("Welcome to consumer");
	
	}

}
