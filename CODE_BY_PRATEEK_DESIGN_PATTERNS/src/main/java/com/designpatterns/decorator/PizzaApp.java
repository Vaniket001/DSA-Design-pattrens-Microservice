package com.designpatterns.decorator;

public class PizzaApp {

	public static void main(String[] args) {
		
		//Basic Pizza
		Pizza pizza = new BasicPizza();
		System.out.println(pizza.getDescription() + " : " + pizza.getCost());
		
		// Add Cheese
		pizza = new CheeseDecorator(pizza);
		System.out.println(pizza.getDescription() + " : " + pizza.getCost());
		
		// Add Olive
		pizza = new OliveDecorator(pizza);
		
		System.out.println(pizza.getDescription() + " : " + pizza.getCost());
	}

}
