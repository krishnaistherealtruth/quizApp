package com.GitProject.QuizApp.Controller;

import com.GitProject.QuizApp.model.Question;
import com.GitProject.QuizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(path = "question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> AllQuestions(){
        return questionService.getAllQuestion();
    }

    @GetMapping("category/{type}")
    public ResponseEntity<List<Question>> getquestionbycategory(@PathVariable String type){
        return questionService.getbyType(type);
    }

    @PostMapping("addQuestion")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
         return questionService.addQuestion(question);
    }

    @DeleteMapping("deleteQuestion/{index_no}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Integer index_no){
        return questionService.deleteQuestion(index_no);
    }
}
