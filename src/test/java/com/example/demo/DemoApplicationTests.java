package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.api.gax.core.CredentialsProvider;
import com.google.api.gax.core.NoCredentialsProvider;

@SpringBootTest
class DemoApplicationTests {

	@Configuration
	public static class Config {
	
		@Bean
    	CredentialsProvider googleCredentials() {
        	return NoCredentialsProvider.create();
    	}
	}

	@Test
	void contextLoads() {
	}

}
