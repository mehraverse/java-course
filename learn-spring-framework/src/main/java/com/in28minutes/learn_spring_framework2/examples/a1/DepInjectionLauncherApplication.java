package com.in28minutes.learn_spring_framework2.examples.a1;

import java.util.Arrays;

//import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
class BusinessClass {

    Dependency1 dependency1;// Field injection, using reflection, needs Autowired

    Dependency2 dependency2;// Filed injection, using reflection, needs Autowired

    // Constructor Injection - Autowired is not mandatory
    public BusinessClass(Dependency1 dependency1, Dependency2 dependency2) {
        this.dependency1 = dependency1;
        this.dependency2 = dependency2;
    }

    public String toString() {
        return String.format("Using %s and %s", dependency1, dependency2);
    }
}

@Component
class Dependency1 {
}

@Component
class Dependency2 {
}

@Configuration
@ComponentScan("com.in28minutes.learn_spring_framework2.examples.a1")
public class DepInjectionLauncherApplication {

    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(DepInjectionLauncherApplication.class);) {
            // context.getBean(GamingConsole.class).up();
            Arrays.stream(context.getBeanDefinitionNames())
                    .forEach(System.out::println);

            System.out.println(context.getBean(BusinessClass.class));
        }
    }
}