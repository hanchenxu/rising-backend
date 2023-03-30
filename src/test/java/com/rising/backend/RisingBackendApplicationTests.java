package com.rising.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
class RisingBackendApplicationTests {

	@Test
	void contextLoads() {
		System.out.println(System.currentTimeMillis());
	}

}
