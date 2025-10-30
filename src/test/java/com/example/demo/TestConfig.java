package com.example.demo;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;

import com.google.api.gax.core.CredentialsProvider;
import com.google.api.gax.core.NoCredentialsProvider;
import com.google.cloud.spring.data.datastore.repository.config.EnableDatastoreRepositories;

//@SpringBootConfiguration
@EnableAutoConfiguration
//@EnableDatastoreRepositories
public class TestConfig {
    
    @Bean
    CredentialsProvider googleCredentials() {
       	return NoCredentialsProvider.create();
    }
}
