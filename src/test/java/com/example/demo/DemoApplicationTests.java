package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

import com.google.cloud.spring.data.datastore.core.DatastoreTemplate;
import com.google.cloud.spring.data.datastore.repository.config.EnableDatastoreRepositories;

@SpringBootTest
//@ContextConfiguration(classes=TestConfig.class)
class DemoApplicationTests {

	@Autowired
//	private ThingRepository repo;
	private DatastoreTemplate tmpl;

	@Test
	void contextLoads() {
	}
}
