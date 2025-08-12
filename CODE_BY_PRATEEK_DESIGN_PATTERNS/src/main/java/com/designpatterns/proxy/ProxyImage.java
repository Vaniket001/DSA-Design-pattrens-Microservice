package com.designpatterns.proxy;

public class ProxyImage implements Image {
	
	private RealImage realImage; // Reference to the real object
	private String fileName;
	
	public ProxyImage(String fileString) {
		this.fileName = fileString;
	}

	@Override
	public void display() {
		
		// Lazy loading: Create the RealImage object only when needed
		if(realImage == null) {
			realImage = new RealImage(fileName);
		}
		
		realImage.display();
		
	}
	

}
