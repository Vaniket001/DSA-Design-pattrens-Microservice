package com.designpatterns.factory;

public class TransportServiceMain {

    public static void main(String... args) {
        
        Transport vehicle = TransportFactory.createTransport("car");
        vehicle.deliver();
    }
}
