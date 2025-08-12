package com.designpatterns.facade.without;

//MicroService for Order Management
public class OrderService {
	
	public String getOrderDetails(String orderId) {
		//Simulate fetching order details
		return "User details for orderId: " + orderId;
	}

}
