package com.GitProject.QuizApp.model;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Response {

    private Integer indexNo;
    private String correct_answer;

}
