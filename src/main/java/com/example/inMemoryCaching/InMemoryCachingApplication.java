package com.example.inMemoryCaching;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class InMemoryCachingApplication {

	public static void main(String[] args) {
		SpringApplication.run(InMemoryCachingApplication.class, args);
	}


}
