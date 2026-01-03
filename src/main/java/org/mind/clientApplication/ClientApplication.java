package org.mind.clientApplication;

import org.mind.bean.Employee;
import org.mind.configuration.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ClientApplication {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(TestConfig.class);

        Employee e = context.getBean(Employee.class);
        System.out.println(e.getId() + "\t\t" + e.getName());

        context.close();
    }
}
