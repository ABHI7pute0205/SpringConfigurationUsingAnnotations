package org.mind.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("person")
public class Person {

	@Autowired  // eka class madhe dusrya class cha object use kara y cha asla tar he use kar to
//	@Qualifier("car")	// here we specify which class object should be call when we have multiple child classes of same parent class 
	private Vehicle vehicle;
	
	public void travel() {
		vehicle.drive();
	}
}
