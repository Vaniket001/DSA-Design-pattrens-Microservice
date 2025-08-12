package com.lcwd.rating;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class RatingServiceMicroServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(RatingServiceMicroServiceApplication.class, args);
		System.out.println("RatingServiceMicroServiceApplication Started !!");
	}

}
