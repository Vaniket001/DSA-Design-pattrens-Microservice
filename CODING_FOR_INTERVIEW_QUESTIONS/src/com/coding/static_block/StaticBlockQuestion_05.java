package com.coding.static_block;

public class StaticBlockQuestion_05 {
	
	/* Q5. can we initialize member variables within static block ? */ //-> Yes
	
	String name;
	static int age;
	
	static {
		StaticBlockQuestion_05 obj = new StaticBlockQuestion_05();
		obj.name = "Aniket";
		age = 25;
		
		System.out.println("Non Static Varaiable :: Name -> " + obj.name);
		System.out.println("Static Varaiable :: Age -> " + age);
		
	}

	public static void main(String args[]) {
		System.out.println("Main Method calling...");
	}
	
}
