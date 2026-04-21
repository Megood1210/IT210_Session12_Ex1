package com.session12.bai1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai1Application {
    public static void main(String[] args) {
        var context = SpringApplication.run(Bai1Application.class, args);

        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}
