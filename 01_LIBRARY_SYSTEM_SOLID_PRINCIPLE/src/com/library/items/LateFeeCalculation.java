package com.library.items;

public class LateFeeCalculation {
	/*
	 * Dependency Inversion Principle - LateFeeCalculatable
	 */
	public double calculateTotalLateFees(LateFeeCalculatable [] items, int days) {
		
		double totalLateFee = 0;
		
		for(LateFeeCalculatable item : items) {
			totalLateFee += item.calculateLateFee(days);
		}
		return totalLateFee;
	}
}
