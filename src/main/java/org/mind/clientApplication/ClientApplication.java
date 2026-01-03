package org.mind.clientApplication;

import org.mind.bean.Company;
import org.mind.bean.Employee;
import org.mind.bean.Person;
import org.mind.configuration.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

public class ClientApplication {
    public static void main(String[] args) {

/* eith je TestConfig.class ye he java che userdefined class ye but ya sobat annotation
   cha use kela ye so @Configuration and | @ComponentScan(basePackages= {"org.mind"})ya so 
   he as XML file sarkh treat hot ye tith predefined and userdefined classes che object bean
   create hotat  AND tyat "TestConfig.class" ch pass kara va lag t simple nahi tar error yeto 
 */  	
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(TestConfig.class);

/* this is of Setter injection Dependency
        Employee e = context.getBean(Employee.class);
        System.out.println(e.getId() + "\t\t" + e.getName());

        context.close();
*/        
        
//        this is Autowired i.e. object dependency 
/*   
        Company company = (Company)context.getBean("company");
        company.showEmployee();
*/
        
//        This code for Qualifier Annotatin
        
        Person person = (Person)context.getBean("person");
        person.travel();
    }
}
