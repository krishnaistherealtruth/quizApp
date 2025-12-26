package com.GitProject.QuizApp.model;


import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "Questions")
@Data
public class Question {


    @Field("index_no")
    private Integer indexNo;
    private String type;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String question;
    private String correct_answer;
}
