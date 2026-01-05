package org.mind.bean;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("bike")
@Primary
/* here primary annotation use with @autowired annotation jar qualifier cha use kara y cha 
 * nasla tar jya pan bean cha object aaplya la pahije tya bean/ class , object la @primary
 * annotation ne mark kara y ch and at upcasting that is runtime create object of the bean
 * class which we mark as a @Primary 
 * 
 * always @auto-wired and @primary sobat use kara y che autowired responsible to create reference
 * of a bean 
 * */
public class Bike implements Vehicle{
	@Override
	public void drive() {
		System.out.println("Bike is Running with speed 90...");
	}

}
