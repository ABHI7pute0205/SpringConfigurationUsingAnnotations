package org.mind.bean;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component("office")
public class OfficeSingleTonBean {
/*
 * @Lookup is used to inject a prototype bean into a singleton bean so that a new instance is 
 * returned every time.
 * 
 * means Lookup cha use jevha singleton bean madhe prototype bean cha obejct calling depend
 * ast and singleton cha problem kay ye purn container level single object as to so tyatun je 
 * pan prototype bean ch obejct create kela to pan single ch create hoto so when we required 
 * multiple object like as per calling of singleton bean / means how many time we call single
 * ton bean as per that prototype bean objects created 
 * 
 *  write a one method which return type is prototype bean and return null means here actually
 *  obejct return every time created 
 *  
 *  mostly used in Singleton bean needs a Prototype bean : mhanje single ton bean madhun 
 *  prototype bean che obejct create zale pahije jevdhya veles singleton bean la call karu 
 *  tevdhya time 
 * */
	@Lookup
	public EmployeeLookUpProtoTypeBean getEmployee() {
		return null;
	}
	
	public void work() {
		EmployeeLookUpProtoTypeBean e = getEmployee();
		System.out.println(System.identityHashCode(e));
	}
}
