package org.mind.clientApplication;

import org.mind.bean.OfficeSingleTonBean;
import org.mind.configuration.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ClientAppLookupAnnotation {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(TestConfig.class);
		OfficeSingleTonBean ofe = (OfficeSingleTonBean)context.getBean("office");
		ofe.work();
		ofe.work();
	}

}
