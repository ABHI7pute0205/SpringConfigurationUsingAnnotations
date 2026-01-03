package org.mind.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
// here we need pass all the packages @ComponentScan |here bean scan the classes and creates
// bean(instance,Object of class) automatically

@ComponentScan(basePackages= {"org.mind"})
public class TestConfig {

}
