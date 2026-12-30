package com.pragma;

import com.mongodb.ReadConcern;
import com.mongodb.WriteConcern;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.pragma",
    "com.pragma.domain",
    "com.pragma.application",
    "com.pragma.infrastructure"
})
public class Application {

    // eventualConsistency: MongoDB supports eventual consistency by default
    // This can be configured via writeConcern and readConcern
    
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public MongoTemplate mongoTemplate(MongoDatabaseFactory mongoDbFactory, MappingMongoConverter converter) {
        MongoTemplate template = new MongoTemplate(mongoDbFactory, converter);
        
        // Configure writeConcern for write operations
        template.setWriteConcern(WriteConcern.ACKNOWLEDGED);
        
        // Configure readConcern for read operations
        template.setReadConcern(ReadConcern.MAJORITY);
        
        return template;
    }
}