package org.mind.bean;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

// component madhe je bean / object create kara y cha ye tya cha refernce asto 
@Component("testscopeRef")
@Scope("prototype")
public class TestScope {

	public TestScope() {
		System.out.println("I am default constructor...");
	}
}
