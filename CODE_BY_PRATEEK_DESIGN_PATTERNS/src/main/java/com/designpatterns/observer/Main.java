package com.designpatterns.observer;

public class Main {

	public static void main(String ...args) {
		
		WeatherStation station = new WeatherStation();
		
		Observer displayDevice = new DisplayDevice();
		Observer mobileDevice = new MobileDevice();
		
		station.attach(displayDevice);
		station.attach(mobileDevice);
		
		station.setTemperature(11);
		
		System.out.println();
		station.detach(displayDevice);
		station.setTemperature(15);
	}
}
