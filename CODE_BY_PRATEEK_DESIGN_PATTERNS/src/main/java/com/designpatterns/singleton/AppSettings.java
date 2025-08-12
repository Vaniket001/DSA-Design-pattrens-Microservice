package com.designpatterns.singleton;

public class AppSettings {
	
	// Step 1: private static instance of the class
	private static AppSettings instance;

	 private String databaseUrl;
	    
	 private String apiKey;
	 
	 // Step 2: private constructor tp prevent direct object creation
	 private AppSettings() {
	        // Reading settings from a configuration file.
	        databaseUrl = "jdbc:mysql://localhost:3306/mydatabase";
	        apiKey = "12345-ABCDE";
	    }
	 // Step 3: public static method to get the single instance
	 public static AppSettings getInstance() {
		 
		 if(instance == null) {
			 instance = new AppSettings();
		 }
		return instance;
		 
	 }
	 
	 public String getDatabaseUrl() {
	        return databaseUrl;
	    }
	    
	    public String getApiKey() {
	        return apiKey;
	    }
}
