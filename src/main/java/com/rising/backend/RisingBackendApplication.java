package com.rising.backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.rising.backend")
@MapperScan("com.rising.backend.mappers")
public class RisingBackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(RisingBackendApplication.class, args);
	}
}
