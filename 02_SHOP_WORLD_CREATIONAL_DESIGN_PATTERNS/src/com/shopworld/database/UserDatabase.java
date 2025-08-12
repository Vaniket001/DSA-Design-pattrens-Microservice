package com.shopworld.database;

public class UserDatabase {

	private static UserDatabase instance;

	private UserDatabase() {
	}

	public static UserDatabase getInstance() {

		if (instance == null) {
			instance = new UserDatabase();
		}

		return instance;
	}

}
