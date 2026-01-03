package org.mind.bean;

import org.springframework.stereotype.Component;

@Component("bike")
public class Bike implements Vehicle{
	@Override
	public void drive() {
		System.out.println("Bike is Running with speed 90...");
	}

}
