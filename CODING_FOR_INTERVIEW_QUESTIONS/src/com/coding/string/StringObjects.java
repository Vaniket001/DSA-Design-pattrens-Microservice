package com.coding.string;

public class StringObjects {

	public static void main(String[] args) {
		
		// Note-
		String str1 = "Hello"; // Only 1 object will be created.
		String str2 = new String("Hi"); // 2 objects will be created.
		
		
		
		/* How many objects will be created for below example? */
		
		String s1= "Hello World";
		String s2= "Hello World";
		String s3= s1;
		String n1= new String("Hello World");
		String n2= new String("Hello World"); // Among all 5 variables(s1,s2,s3,n1 and n2) total 2 0bjects will be created.
		
		System.out.println(s1==s2);
		System.out.println(s2==s3);
		System.out.println(s3==s1);
		
		System.out.println(s1==n1);
		System.out.println(n1==n2);

	}

}
