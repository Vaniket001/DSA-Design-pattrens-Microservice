package com.designpatterns.facade.without;

// MicroService for User Management
public class UserService {

	public String getUserDetails(String userId) {
		//Simulate fetching user details
		return "User details for userId: " + userId;
	}
}
