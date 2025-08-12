package com.coding.interview1;

public class NullArgumentInMethodOverloading {

	public static void main(String[] args) {
		
		test(null);
	}
	
	public static void test(Object obj) {
		System.out.println("Object test method");
	}
	
	public static void test(String str) {
		System.out.println("String test method");
	}
	
//	public static void test(StringBuffer strBuffer) {
//		System.out.println("StringBuffer test method");
//	}
//	
//	public static void test(StringBuilder strBuilder) {
//		System.out.println("StringBuilder test method");
//	}
}
