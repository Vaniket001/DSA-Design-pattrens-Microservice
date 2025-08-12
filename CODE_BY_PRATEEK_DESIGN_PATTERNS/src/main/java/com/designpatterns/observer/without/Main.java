package com.designpatterns.observer.without;

public class Main {

	public static void main(String ...args) {
		
		DisplayDevice device = new DisplayDevice();
		WeatherStation station = new WeatherStation(device);
		
		station.setTemperature(15);
		station.setTemperature(17);
	}
}
