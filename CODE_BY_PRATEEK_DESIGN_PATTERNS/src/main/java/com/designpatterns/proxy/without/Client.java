package com.designpatterns.proxy.without;

public class Client {

	public static void main(String[] args) {
		
		// Violation: Directly creating RealImage objects.
		// This means the expensive operation (loading the image) happens immediately,
		// even if the image is not displayed right away.
		Image img1 = new RealImage("dog.png");
		Image img2 = new RealImage("cat.png");
		
		// Displaying the image. The image is already loaded, so there's no lazy loading.
		img1.display();
		img1.display();
	}
}