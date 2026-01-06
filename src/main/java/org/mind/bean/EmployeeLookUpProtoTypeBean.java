package org.mind.bean;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//  set scope prototype means multiple objects created every time getBean() calls but in this 
//  case ew use Lookup annotation 

@Scope("prototype")
public class EmployeeLookUpProtoTypeBean {

	public EmployeeLookUpProtoTypeBean() {
		System.out.println("New Employee Created...");
	}
}
