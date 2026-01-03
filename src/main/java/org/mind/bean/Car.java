package org.mind.bean;

import org.springframework.stereotype.Component;

@Component("car")
public class Car implements Vehicle{
	@Override
	public void drive() {
		System.out.println("Car is Running with speed 150 ....");
	}

}
