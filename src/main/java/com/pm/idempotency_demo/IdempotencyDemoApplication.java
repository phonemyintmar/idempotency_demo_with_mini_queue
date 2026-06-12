package com.pm.idempotency_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class IdempotencyDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(IdempotencyDemoApplication.class, args);
	}

}
