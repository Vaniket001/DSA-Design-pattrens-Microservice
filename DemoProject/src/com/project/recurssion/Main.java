package com.project.recurssion;

public class Main {

	public static void main(String[] args) {
		
		message();
	}
	
	public static void message() {
		System.out.println("Hello World !!");
		message1();
		System.out.println("Hello World !!");
	}
	public static void message1() {
		System.out.println("Hello World-1 !!");
		message2();
		System.out.println("Hello World-11 !!");
	}
	public static void message2() {
		System.out.println("Hello World-2 !!");
		message3();
		System.out.println("Hello World-22 !!");
	}
	public static void message3() {
		System.out.println("Hello World-3 !!");
		message4();
		System.out.println("Hello World-33 !!");
	}
	public static void message4() {
		System.out.println("Hello World-4 !!");
	}

}
