package com.designpatterns.facade;

public class Facade {

	private UserService userService;
	private OrderService orderService;
	private PaymentService paymentService;

	public Facade() {
		this.userService = new UserService();
		this.orderService = new OrderService();
		this.paymentService = new PaymentService();
	}

	public String getUserDetails(String userId) {
		return userService.getUserDetails(userId);
	}

	public String getOrderDetails(String orderId) {
		return orderService.getOrderDetails(orderId);
	}

	public String getPaymentDetails(String paymentId) {
		return paymentService.getPaymentDetails(paymentId);
	}
}
