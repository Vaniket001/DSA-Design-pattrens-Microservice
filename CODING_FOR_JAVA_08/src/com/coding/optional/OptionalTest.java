package com.coding.optional;

import java.util.Optional;

public class OptionalTest {

	public static void main(String[] args) {
		
		String name = "";
		Optional<String> optional = Optional.ofNullable(name);
		
		if(optional.isPresent() && !optional.get().isEmpty()) {
			System.out.println(name + " value");
		}else {
			System.out.println("null value");
		}
		
	}

}
