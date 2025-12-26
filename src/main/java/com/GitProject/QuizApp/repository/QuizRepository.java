package com.GitProject.QuizApp.repository;

import com.GitProject.QuizApp.model.Quiz;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface QuizRepository extends MongoRepository<Quiz,String> {


}
