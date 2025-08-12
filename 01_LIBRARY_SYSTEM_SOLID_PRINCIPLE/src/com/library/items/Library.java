package com.library.items;

public class Library {

	private LibraryItem[] items;

	public Library(LibraryItem[] items) {
		super();
		this.items = items;
	}
	
	public double calculateTotalvalue() {
		double totalvalue =0;
		/*
		 * Liskov Substitution Principle - LibraryItem
		 */
		for(LibraryItem item : items) {
			totalvalue += item.getValue();
		}
		
		return totalvalue;
	}
	
}
