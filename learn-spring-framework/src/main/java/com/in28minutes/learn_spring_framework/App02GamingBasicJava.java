package com.in28minutes.learn_spring_framework;

//import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App02GamingBasicJava {
    public static void main(String[] args) {
        // var game = new MarioGame();
        var context = new AnnotationConfigApplicationContext(HelloWorldConfiguration.class);
        // new app context to create beans using config file
        System.out.println(context.getBean("person4Qualifier"));
        // System.out.println(context.getBean(Address.class));
        // Arrays.stream(context.getBeanDefinitionNames())
        // .forEach(System.out::println);
        context.close();
    }
}
