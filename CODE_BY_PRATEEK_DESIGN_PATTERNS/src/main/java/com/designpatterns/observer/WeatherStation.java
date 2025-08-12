package com.designpatterns.observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {
	
	private float temperature;
	
	private List<Observer> observerList;
	
	public WeatherStation() {
		observerList = new ArrayList<>();
	}
	
	public void setTemperature(float temp) {
		this.temperature = temp;
		notifyObservers();
	}

	@Override
	public void attach(Observer obs) {
		observerList.add(obs);
	}

	@Override
	public void detach(Observer obs) {
		observerList.remove(obs);
	}

	@Override
	public void notifyObservers() {
		for(Observer obs : observerList) {
			obs.update(temperature);
		}
	}

}
