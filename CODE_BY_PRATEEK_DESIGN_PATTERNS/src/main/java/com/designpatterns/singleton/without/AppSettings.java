package com.designpatterns.singleton.without;

public class AppSettings {

    private String databaseUrl;
    
    private String apiKey;
    
    // The constructor is public, allowing multiple instances to be created, violating the Singleton Design Pattern.
    // A Singleton class should have a private constructor to restrict instantiation.
    public AppSettings() {
        // Reading settings from a configuration file.
        // Every new instance of AppSettings will redundantly load this data, leading to potential inefficiencies.
        databaseUrl = "jdbc:mysql://localhost:3306/mydatabase";
        apiKey = "12345-ABCDE";
    }
    
    // Getter for databaseUrl. However, multiple instances could lead to inconsistent values being accessed.
    public String getDatabaseUrl() {
        return databaseUrl;
    }
    
    // Getter for apiKey. Like databaseUrl, multiple instances could lead to inconsistency.
    public String getApiKey() {
        return apiKey;
    }
}

// Comments on the overall code:
// 1. The class violates the Singleton principle by allowing multiple instances to be created.
// 2. There is no static field or method to control the instantiation of this class, which would ensure only one instance exists.
// 3. In a multi-threaded environment, multiple threads could create separate instances, leading to unexpected behavior.
// 4. To follow the Singleton pattern:
//    - Make the constructor private.
//    - Introduce a static instance field (e.g., `private static AppSettings instance`).
//    - Provide a public static method (e.g., `getInstance()`) to return the single instance.
// 5. Ensure thread safety when initializing the single instance to avoid race conditions.
