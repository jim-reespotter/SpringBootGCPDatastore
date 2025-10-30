package com.example.demo;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.Bean;

import com.google.api.gax.core.CredentialsProvider;
import com.google.api.gax.core.NoCredentialsProvider;

@SpringBootConfiguration
public class TestConfig {
    
    @Bean
    CredentialsProvider googleCredentials() {
       	return NoCredentialsProvider.create();
    }
}
