package com.designpatterns.abstractfactory.without;

public class Application {
	
	/*
	 * Summary of Issues:
	 * 
	 * Direct Instantiation: Classes like WindowsButton,
	 * WindowsScrollBar, and MacOSButton are directly instantiated, tightly coupling
	 * the application to specific implementations.
	 * 
	 * No Factory Abstraction: 
	 * There's no factory interface to create families of objects for different platforms
	 * (e.g., Windows, MacOS). 
	 * 
	 * Violation of Open/Closed Principle (OCP): 
	 * Adding a new platform or set of components (e.g., Linux) would require modifying the
	 * Application class, which is against the OCP.
	 */

    public static void main(String[] args) {
        
        // Violation 1: The application is directly instantiating specific classes.
        // By doing this, the application code is tightly coupled to concrete implementations
        // like WindowsButton and WindowsScrollBar. This defeats the purpose of the Abstract
        // Factory pattern, which aims to provide a way to create families of related objects 
        // without specifying their concrete classes.
        WindowsButton button = new WindowsButton();
        WindowsScrollBar scrollbar = new WindowsScrollBar();
        
        // Rendering the Windows button and scrollbar.
        button.render();
        scrollbar.scroll();

        // Violation 2: Adding another UI component (e.g., MacOSButton) directly into the
        // application code violates the Open/Closed Principle (OCP).
        // If you want to add more UI elements for another OS or platform, you need to modify
        // this class, which increases maintenance effort and error risk.
        MacOSButton macButton = new MacOSButton();
        macButton.render();

        // Violation 3: No abstraction or factory is being used to encapsulate object creation.
        // The Abstract Factory pattern requires creating an interface or abstract class to 
        // represent a factory, which will then be used to create related objects (e.g., buttons 
        // and scrollbars). This implementation lacks any abstraction, making it inflexible and 
        // difficult to scale.
    }
}
