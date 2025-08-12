package com.designpatterns.factory.without;

public class Bike implements Transport {

	@Override
	public void deliver() {
		System.out.println("Deliver By Bike");
	}

}
