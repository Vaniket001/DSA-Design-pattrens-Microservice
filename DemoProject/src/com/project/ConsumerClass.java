package com.project;

import java.util.function.Consumer;

public class ConsumerClass implements Consumer<String> {

	@Override
	public void accept(String baseUrl) {
		// baseUrl = "https://localhost";
		String finalUrl = baseUrl + "/getProdect";
		
		String Data = "Calling the url by using rest template and story";
		saveDataToDatabase();
		
	}
	
	private String saveDataToDatabase() {
	   // save the data into database;
		return "Success";
	}

}
