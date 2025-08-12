package com.solidprinciples.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceClassB {
	


	@Autowired
	private ServiceCalssA serviceCalssA;
	
	public void methodB() {
		System.out.println("Service Class Method B");
	}
}
