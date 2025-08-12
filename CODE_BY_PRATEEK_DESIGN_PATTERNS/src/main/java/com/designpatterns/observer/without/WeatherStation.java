package com.designpatterns.observer.without;

public class WeatherStation {

    private float temperature;
    private DisplayDevice displayDevice; // can be multiple such devices later on
//    private MobileDevice mobileDevice; //MobileDevice Not created yet, Once we create and implement here which will violate open/close principle.

    // Comment: This design assumes only one display device can be associated at a time.
    // Limitation: The Observer Pattern allows multiple observers (display devices in this case).
    // This implementation does not support multiple observers.
    public WeatherStation(DisplayDevice displayDevice) {
        this.displayDevice = displayDevice;
    }

    public void setTemperature(float temp) {
        this.temperature = temp;
        notifyDevice();
    }

    // Comment: Directly calling `showTemp` on the specific display device tightly couples
    // the WeatherStation with the DisplayDevice.
    // Issue: The WeatherStation class is dependent on the concrete implementation of DisplayDevice.
    // This violates the **Open/Closed Principle** and makes the code less flexible.
    public void notifyDevice() {
        displayDevice.showTemp(temperature);
    }
}
