package com.designpatterns.composite.without;

public class FileSystemApp {

	/*
	 * The provided code violates the Composite Design Pattern because it does not
	 * treat File and Folder objects uniformly. The Composite Design Pattern is used
	 * to compose objects into tree structures to represent part-whole hierarchies.
	 * It allows clients to treat individual objects (File) and compositions of
	 * objects (Folder) uniformly.
	 */
	public static void main(String[] args) {
		
		File file1 = new File("File1.txt");
		File file2 = new File("File2.txt");
		
		Folder folder = new Folder("Documents");
		folder.addFile(file1);
		folder.addFile(file2);
		
		// Violation: The client code treats File and Folder objects differently.
		// It cannot add a Folder object to another Folder object, which limits
		// the ability to create a nested hierarchy.
		folder.showDetails();
	}
}