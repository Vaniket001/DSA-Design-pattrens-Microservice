package com.coding.string;

import java.util.Arrays;

public class PasswordStore {

	public static void main(String[] args) {
		
		/*
		 * When dealing with passwords in Java, it is recommended to store them in a
		 * char[] (character array) rather than a String
		 */
		
		/*
		 * 1. String vs char[] for Passwords Immutable Nature of String: Strings in Java
		 * are immutable, meaning once created, they cannot be modified. If you store a
		 * password in a String, it will remain in memory until the Garbage Collector
		 * clears it. This can be a security risk as the password might be available in
		 * memory for a long time. char[] is Mutable: With char[], you can explicitly
		 * overwrite the data (e.g., by filling the array with blank characters or
		 * zeros) as soon as the password is no longer needed, reducing the time it
		 * resides in memory.
		 * 
		 * 2. Security Implications Passwords stored in a String can potentially be
		 * visible in memory dumps or logs (if mistakenly logged). A char[] allows for
		 * better control since you can clear sensitive data immediately after use.
		 */
		
		 char[] password = {'s', 'e', 'c', 'r', 'e', 't'};

	        try {
	            // Use the password safely here
	            System.out.println("Password Length: " + password.length);
	        } finally {
	            // Clear the password from memory after use
	            Arrays.fill(password, '\0');
	        }
	}
	

}
