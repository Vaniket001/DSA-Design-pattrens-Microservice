package com.coding.static_block;

public class Static_And_Non_Static_Block {
	
	Static_And_Non_Static_Block(){
		System.out.println("Constructos Calling...");
	}

	/* Q. What will be the OUTPUT of executing following class ? */
	public static void main(String[] args) {
	
		System.out.println("Main Method Calling...");
//		new Static_And_Non_Static_Block();
	}
	
	static {
		System.out.println("Static Block Calling...");
	}

	{
		System.out.println("Instatance Initialization Block Calling...");
	}
}
