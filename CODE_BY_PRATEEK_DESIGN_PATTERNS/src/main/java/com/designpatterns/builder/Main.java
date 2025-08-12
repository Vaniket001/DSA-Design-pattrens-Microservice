package com.designpatterns.builder;

public class Main {

	public static void main(String[] args) {

		House house = new House.HouseBuilder("Concrete", "Wood", "Single")
				.setHasGarage(false)
				.setHasGarden(false)
				.sethasSwimmingPool(true)
				.build();

		System.out.println(house);
	}
}
