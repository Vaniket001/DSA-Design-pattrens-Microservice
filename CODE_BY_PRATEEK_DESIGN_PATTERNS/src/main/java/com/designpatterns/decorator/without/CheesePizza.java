package com.designpatterns.decorator.without;

public class CheesePizza extends BasicPizza {

	@Override
	public String getDescription() {
		return super.getDescription() + ", Cheese";
	}

	@Override
	public double getCost() {
		return super.getCost() + 1.00;
	}
}
