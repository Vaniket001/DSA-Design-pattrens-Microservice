package com.lcwd.hotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class HotelServiceMicroServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelServiceMicroServiceApplication.class, args);
		System.out.println("HotelServiceMicroServiceApplication Started !!");
	}

}
