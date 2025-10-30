package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

@SpringBootTest
@ContextConfiguration(classes=TestConfig.class)
class DemoApplicationTests {

	@Autowired
	private ThingRepository repo;

	@Test
	void contextLoads() {
	}
}
