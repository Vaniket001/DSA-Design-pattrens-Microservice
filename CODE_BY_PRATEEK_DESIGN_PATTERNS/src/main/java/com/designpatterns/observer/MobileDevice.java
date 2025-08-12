package com.designpatterns.observer;

public class MobileDevice implements Observer {

	@Override
	public void update(float temp) {
		System.out.println("Displaying temperature on MobileDevice :" + temp);
	}
}
