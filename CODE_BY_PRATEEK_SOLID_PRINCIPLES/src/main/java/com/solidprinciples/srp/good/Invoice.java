package com.solidprinciples.srp.good;

public class Invoice {

	private double amount;
	
	public Invoice(double amount) {
		this.amount = amount;
	}
	
	public void generateInvoice() {
		System.out.println("Invoice generated and printed for the amount " + amount);
	}
}
