package com.designpatterns.proxy;

public class Client {

	public static void main(String[] args) {

		// Using the ProxyImage to control access to RealImage
		Image img1 = new ProxyImage("dog.png");
		Image img2 = new ProxyImage("cat.png");

		// The image is loaded only when display() is called
		img1.display(); // Loading happens here
		img1.display(); // No loading, image is already loaded
	}
}