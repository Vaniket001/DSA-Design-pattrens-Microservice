package com.designpatterns.decorator.without;

public class PizzaApp {

	/*
	 * The code violates the Decorator Design Pattern because it uses inheritance
	 * (e.g., CheeseOlivePizza extends CheesePizza) instead of dynamically adding
	 * behavior through composition, which is the core principle of the pattern.
	 * This leads to rigid class hierarchies, lack of runtime flexibility, and a
	 * violation of the Open/Closed Principle.
	 */
	public static void main(String[] args) {

		Pizza pizza = new CheeseOlivePizza();
		System.out.println(pizza.getDescription() + " : " + pizza.getCost());
	}

}
