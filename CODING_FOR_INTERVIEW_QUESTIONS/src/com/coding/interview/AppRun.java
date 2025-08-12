package com.coding.interview;

import java.io.IOException;

public class AppRun {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		Runtime runTime = Runtime.getRuntime();
		
		Process pr = runTime.exec("notepad.exe");
		Thread.sleep(4000);
		pr.destroy();

	}

}
