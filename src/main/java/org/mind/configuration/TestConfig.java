package org.mind.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/*here we need pass all the packages @ComponentScan |here bean scan the classes and creates
bean(instance,Object of class) automatically
“org.mind package आणि त्याच्या sub-packages scan कर” as  @ComponentScan yat sangitl 
 -Spring container सुरू होताना @ComponentScan दिलेल्या package मधील @Component, @Service अशा classes 
scan करून त्यांचे object तयार करतो आणि container मध्ये ठेवतो.

*/
@Configuration
@ComponentScan(basePackages= {"org.mind"})
public class TestConfig {

}
