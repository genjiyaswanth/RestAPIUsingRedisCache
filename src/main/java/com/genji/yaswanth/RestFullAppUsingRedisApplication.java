package com.genji.yaswanth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RestFullAppUsingRedisApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestFullAppUsingRedisApplication.class, args);
	}

}
