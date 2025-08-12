package com.designpatterns.composite;

public class FileSystemApp {

    public static void main(String[] args) {

        // Create File objects (leaf nodes)
        FileSystemComponent file1 = new File("File1.txt");
        FileSystemComponent file2 = new File("File2.txt");
        file1.showDetails();

        // Create a Folder object (composite node)
        Folder folder = new Folder("Documents"); // Use Folder reference
        folder.addComponent(file1); // Add File to Folder   
        folder.addComponent(file2); // Add File to Folder

        // Create another Folder object (composite node)
        Folder subFolder = new Folder("Downloads"); // Use Folder reference
        subFolder.addComponent(new File("File3.txt")); // Add File to Folder
        
        folder.addComponent(subFolder); // Add Sub Folder to Folder

        // Show details of the entire hierarchy
        folder.showDetails();
    }
}