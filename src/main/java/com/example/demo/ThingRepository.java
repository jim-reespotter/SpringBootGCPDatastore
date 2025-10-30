package com.example.demo;

import org.springframework.data.annotation.Id;
import org.springframework.stereotype.Repository;

import com.google.cloud.spring.data.datastore.core.mapping.Entity;
import com.google.cloud.spring.data.datastore.repository.DatastoreRepository;

@Repository
public interface ThingRepository extends 
        DatastoreRepository<ThingRepository.Thing, Long> {
    
    @Entity
    public class Thing {

        @Id
        private Long id;
    }


}
