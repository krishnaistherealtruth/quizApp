package com.GitProject.QuizApp.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document
public class Quiz {

    @Id
    private String id;
    private String title;
    private List<Question> questions;
}
