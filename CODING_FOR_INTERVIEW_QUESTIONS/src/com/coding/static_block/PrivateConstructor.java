package com.coding.static_block;

public class PrivateConstructor {

	private String name;
	
	private PrivateConstructor() {
		name = "My name is Private Constructor";
	}
	
	public static void main(String[] args) {	

		PrivateConstructor obj = new PrivateConstructor(); // Within the class- private construction can be called directly.
		System.out.println("Within Class obj - " + obj.name); 
	}
	
	static {
		PrivateConstructor obj = new PrivateConstructor();
	}
	
	public static String createObject() {
		PrivateConstructor obj = new PrivateConstructor();
		return obj.name;
	}

}
