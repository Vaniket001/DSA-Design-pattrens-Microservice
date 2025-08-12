package com.designpatterns.observer;

public class DisplayDevice implements Observer {

	@Override
	public void update(float temp) {
		System.out.println("Displaying temperature on DisplayDevice :" + temp);
	}

}
