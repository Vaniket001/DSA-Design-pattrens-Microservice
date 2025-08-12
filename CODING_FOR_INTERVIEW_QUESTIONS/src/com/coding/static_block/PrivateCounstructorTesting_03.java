package com.coding.static_block;

public class PrivateCounstructorTesting_03 {
	
	/* Q3. How can we create objects(Outside class) if we make the constructor private ? */
	

	public static void main(String args[]) {
		System.out.println("Main Method calling...");
		
		// Outside the class- private construction can not be called directly.
		/* PrivateConstructor obj = PrivateConstructor(); */ 
		
		String name = PrivateConstructor.createObject();
		System.out.println("Calling private contructor indirectly out side class -> "+ name);
	}
	
}
