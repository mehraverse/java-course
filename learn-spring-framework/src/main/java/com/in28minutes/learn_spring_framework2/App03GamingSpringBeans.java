package com.in28minutes.learn_spring_framework2;

//import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.in28minutes.learn_spring_framework2.game.GameRunner;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.in28minutes.learn_spring_framework2.game")
public class App03GamingSpringBeans {

    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(App03GamingSpringBeans.class);) {
            // context.getBean(GamingConsole.class).up();
            context.getBean(GameRunner.class).run();
        }
    }
}