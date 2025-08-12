package com.designpatterns.abstractfactory;

public class MacOSButton implements Button {

	@Override
	public void render() {
		System.out.println("Rendering MacOS button");
	}

}
