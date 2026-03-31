package com.surelock.surelockapplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SurelockApplication {
    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(SurelockApplication.class, args);
    }
}
