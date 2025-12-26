package com.GitProject.QuizApp.model;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document
public class QuestionWrapper {

    @Field("index_no")
    private Integer indexNo;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String question;

    public QuestionWrapper(Integer indexNo, String option1, String option2, String option3, String option4, String question) {
        this.indexNo = indexNo;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.question = question;
    }


}
