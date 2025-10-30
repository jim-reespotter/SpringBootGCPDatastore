package com.example.demo;

import org.springframework.cloud.gcp.data.datastore.core.mapping.Entity;
import org.springframework.cloud.gcp.data.datastore.repository.DatastoreRepository;
import org.springframework.data.annotation.Id;
import org.springframework.stereotype.Repository;

@Repository
public interface ThingRepository extends DatastoreRepository<ThingRepository.Thing, Long> {
    
    @Entity
    public class Thing {

        @Id
        private Long id;
    }


}
