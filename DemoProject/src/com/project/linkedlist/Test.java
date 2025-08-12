package com.project.linkedlist;

public class Test {

	public static void main(String[] args) {

		int num= 86399;
		int h = 86399/3600;
		int rem= 86399%3600;	
		int m = rem/60;
		int s = rem%60;
		System.out.println(h + ":" + m + ":" + s);
		
//		for(int i = 'A'; i<= 'Z'; i++) {
//			System.out.print(i + ", ");
//		
//		}
		
		for(int i = 'A'; i<= 'Z'; i++) {
			System.out.print((char)(i+32) + ", ");
		}
	}

}
