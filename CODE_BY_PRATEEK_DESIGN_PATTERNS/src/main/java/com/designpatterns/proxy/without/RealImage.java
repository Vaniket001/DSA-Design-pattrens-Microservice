package com.designpatterns.proxy.without;

public class RealImage implements Image {
	
	private String fileName;
	
	public RealImage(String fileName) {
		this.fileName = fileName;
		// Violation: The expensive operation (loading the image) is performed in the constructor.
		// This means the image is loaded as soon as the object is created, even if it's not needed yet.
		loadImageFromDisk(); // Expensive Operation
	}
	
	private void loadImageFromDisk() {
		System.out.println("Loading image from disk " + fileName);
	}

	@Override
	public void display() {
		// Violation: The image is already loaded, so there's no benefit of lazy loading.
		System.out.println("Displaying: " + fileName);
	}
}