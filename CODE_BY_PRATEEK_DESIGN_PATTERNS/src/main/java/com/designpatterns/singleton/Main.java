package com.designpatterns.singleton;

public class Main {

	public static void main(String... args) {
		
		AppSettings appSettings= AppSettings.getInstance();
		AppSettings appSettingsCopy= AppSettings.getInstance();

		System.out.println(appSettings.getDatabaseUrl());
		System.out.println(appSettings.getApiKey());
		
		System.out.println(appSettings == appSettingsCopy); //true
		System.out.println(appSettings.getApiKey() == appSettingsCopy.getApiKey()); // true
	}
}
