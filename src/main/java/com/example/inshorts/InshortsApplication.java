package com.example.inshorts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class InshortsApplication {

	public static void main(String[] args) {
		SpringApplication.run(InshortsApplication.class, args);
	}

}
