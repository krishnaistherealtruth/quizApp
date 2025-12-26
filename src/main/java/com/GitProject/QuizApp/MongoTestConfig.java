package com.GitProject.QuizApp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoTestConfig {

    @Bean
    CommandLineRunner testMongo(MongoTemplate mongoTemplate) {
        return args -> {
            System.out.println("Connected DB: " + mongoTemplate.getDb().getName());
        };
    }
}
