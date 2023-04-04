package com.rising.backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@EnableWebMvc
@SpringBootApplication(scanBasePackages = "com.rising.backend")
@MapperScan("com.rising.backend.mappers")
public class RisingBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(RisingBackendApplication.class, args);
	}
}
