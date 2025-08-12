package com.lcwd.user.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableEurekaClient
@EnableFeignClients
public class UserServiceMicroServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserServiceMicroServiceApplication.class, args);
		System.out.println("UserServiceMicroServiceApplication Started !!");
	}

}
