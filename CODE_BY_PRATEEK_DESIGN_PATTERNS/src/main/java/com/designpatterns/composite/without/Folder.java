package com.designpatterns.composite.without;

import java.util.ArrayList;
import java.util.List;

public class Folder {

	private String name;
	
	// Violation: The Folder class directly manages a list of File objects.
	// This restricts the ability to add other Folder objects (composite objects)
	// to the folder, which is a key requirement of the Composite Pattern.
	private List<File> files = new ArrayList<>();
	
	public Folder(String name) {
		this.name = name;
	}
	
	// Violation: The addFile method only accepts File objects.
	// It cannot accept Folder objects, which limits the flexibility of the hierarchy.
	public void addFile(File file) {
		files.add(file);
	}
	
	public void showDetails() {
		System.out.println("Folder : " + name);
		// Violation: The Folder class directly interacts with File objects.
		// This tightly couples the Folder class to the File class, making it impossible
		// to treat File and Folder objects uniformly.
		for(File file : files) {
			file.showDetails();
		}
	}
}