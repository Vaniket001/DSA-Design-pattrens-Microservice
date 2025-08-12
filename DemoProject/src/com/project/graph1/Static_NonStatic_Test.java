package com.project.graph1;

public class Static_NonStatic_Test {
	
	public Static_NonStatic_Test() {
		System.out.println("Constructor !!");
	}

	public static void main(String[] args) {
		
		System.out.println("Main Method !!");
//		Static_NonStatic_Test t = new Static_NonStatic_Test();
		Static_NonStatic_Test t = new Static_NonStatic_Test();
	}
	
	static {
		System.out.println("Static Block 1st");
	}
	
	{
		System.out.println("Instance block 1st");
	}
	
	static {
		System.out.println("Static Block 2nd");
	}
	
	{
		System.out.println("Instance block 2nd");
	}
	

}
