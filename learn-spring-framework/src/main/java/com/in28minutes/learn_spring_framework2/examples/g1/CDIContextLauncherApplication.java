package com.in28minutes.learn_spring_framework2.examples.g1;

import java.util.Arrays;
//import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
class BusinessService {
    private DataService dataService;

    public DataService getDataService() {

        return dataService;
    }

    @Inject
    public void setDataService(DataService dataService) {
        System.out.println("Setting dataservice");
        this.dataService = dataService;
    }

}

@Named
class DataService {

}

@Configuration
@ComponentScan("com.in28minutes.learn_spring_framework2.examples.g1")
public class CDIContextLauncherApplication {

    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(CDIContextLauncherApplication.class);) {
            // context.getBean(GamingConsole.class).up();
            Arrays.stream(context.getBeanDefinitionNames())
                    .forEach(System.out::println);

            System.out.println(context.getBean(BusinessService.class).getDataService());
        }
    }
}