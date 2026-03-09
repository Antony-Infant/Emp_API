package com.Anton.AutoMobile;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class AutoMobileApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(AutoMobileApplication.class, args);

        //With Component
        //Car car = context.getBean(Car.class);

        //Without Component
        Car car = new Car(context.getBean(Engine.class));
        car.sira();


    }
}

