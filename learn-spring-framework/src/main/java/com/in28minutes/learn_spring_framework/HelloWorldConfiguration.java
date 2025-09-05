package com.in28minutes.learn_spring_framework;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

record Person(String name, int age, Address address) {
};

record Address(String firstLine, String secondLine) {
};

@Configuration
public class HelloWorldConfiguration {
    @Bean
    public Person person() {
        return new Person("Ravi", 20, new Address("Main street", "Utrecht"));
    }

    /*
     * @Bean
     * Person person2MethodCall() {
     * return new Person(name(), age(), address());
     * }
     */

    @Bean
    public String name() {
        return "Hello";
    }

    @Bean
    public int age() {
        return 15;
    }

    @Bean
    public Person person4Qualifier(String name, int age, @Qualifier("address3qualifier") Address address2) {
        return new Person(name, age, address2);
    }

    @Bean(name = "address2")
    @Primary
    public Address address2() {
        return new Address("Baker Street", "London");
    }

    @Bean(name = "address3")
    @Qualifier("address3qualifier")
    public Address address3() {
        return new Address("Bakered Street", "London");
    }

    @Bean
    public Person person2MethodCall() {
        return new Person(name(), age(), address2());
    }
}
