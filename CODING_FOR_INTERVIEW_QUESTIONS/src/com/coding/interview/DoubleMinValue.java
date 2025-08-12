package com.coding.interview;

public class DoubleMinValue {

	public static void main(String[] args) {
		
		/*
		 * What is the value of double MIN_VALUE 
		 * Which one is bigger - Double MIN_VALUE OR 0.0d ?
		 * Which one is bigger - Double MIN_VALUE OR NEGATIVE_INFINITY ?
		 */
		
		System.out.println(Double.MAX_VALUE); // Double MIN_VALUE is actually a Positive (+ve) number
		
		System.out.println(Long.MIN_VALUE);// -ve
		System.out.println(Integer.MIN_VALUE);// -ve
		
		System.out.println(Math.min(Double.MIN_VALUE, 0.0d));// +ve
		System.out.println(Math.min(Float.MIN_VALUE, 0.0f));// +ve
		
		System.out.println(Math.min(Integer.MIN_VALUE, 0));
		
		System.out.println(Math.min(Integer.MIN_VALUE, Double.MIN_VALUE));
		
		System.out.println(Math.min(Double.NEGATIVE_INFINITY, Double.MIN_VALUE));
		
		System.out.println(Math.min(Double.NEGATIVE_INFINITY, Integer.MIN_VALUE));
        

	}

}
