package com.GitProject.QuizApp.repository;

import com.GitProject.QuizApp.model.Question;
import org.apache.catalina.Pipeline;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

@org.springframework.stereotype.Repository
public interface QuestionRepository extends MongoRepository<Question,String> {

    List<Question> findByType(String type);

    void deleteByIndexNo(Integer indexNo);

    @Aggregation(pipeline = {
            "{ $match: { type: ?1 } }",
            "{$sample: { size: ?0 } }"
    })
    List<Question> findRandomQuestionByType(int numQ,String type);
}
