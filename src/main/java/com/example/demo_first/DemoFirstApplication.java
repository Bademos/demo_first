package com.example.demo_first;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoFirstApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoFirstApplication.class, args);
		System.out.println("Welcome to my first app!");
	}

}
