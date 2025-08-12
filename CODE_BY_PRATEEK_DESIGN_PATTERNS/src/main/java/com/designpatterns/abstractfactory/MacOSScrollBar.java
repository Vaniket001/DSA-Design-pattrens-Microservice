package com.designpatterns.abstractfactory;

public class MacOSScrollBar implements ScrollBar {

	@Override
	public void scroll() {
		System.out.println("Scrolling MacOS scrollbar");
	}

}
