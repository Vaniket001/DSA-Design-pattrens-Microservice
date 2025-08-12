package com.solidprinciples.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class ServiceCalssA {

	
	private ServiceClassB serviceClassB;
	

	@Autowired
	public void setServiceClassB(@Lazy ServiceClassB serviceClassB) {// setter injection
		this.serviceClassB = serviceClassB;
	}

	public void methodA() {
		System.out.println("Service Class Method A");
		serviceClassB.methodB();
	}
}
