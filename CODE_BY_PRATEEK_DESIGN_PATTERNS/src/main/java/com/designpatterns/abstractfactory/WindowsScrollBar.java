package com.designpatterns.abstractfactory;

public class WindowsScrollBar implements ScrollBar {

	@Override
	public void scroll() {
		System.out.println("Scrolling windows scrollbar");
	}

}
