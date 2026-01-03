package org.mind.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("company")
public class Company {

	@Autowired
	private Employee employee;
	
	public void setEmployee(Employee employee) {
		this.employee=employee;
	}
	
	public void showEmployee() {
		System.out.println(employee.getId()+"\t\t"+employee.getName());
	}
}
