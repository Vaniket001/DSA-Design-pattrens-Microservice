package com.coding.static_block;

public class StaticBlock_Test {

	/*
	 * Java Static Block Interview Questions:
	 * 
	 * Q1. Explain static blocks in java. Q2. How can we run a java program without
	 * making any object? & Similarity and difference between static block and
	 * static method? Q3. How can we create objects if we make the constructor
	 * private ? Q4. Is it possible to compile and run a java program without
	 * writing main() method ? Q5. can we initialize member variables within static
	 * block ?
	 * 
	 */

	public static void main(String... arr) {

		System.out.println("Main Tesing Class");

		/*
		 * Q4. Is it possible to compile and run a java program without writing main()
		 * method ?
		 */
//		StaticBlockQuestion_04 obj = new StaticBlockQuestion_04();

		int age = StaticBlockQuestion_04.age;
		System.out.println("Age :: " + age);
	}

}
