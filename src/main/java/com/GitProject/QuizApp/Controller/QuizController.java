package com.GitProject.QuizApp.Controller;

import com.GitProject.QuizApp.model.QuestionWrapper;
import com.GitProject.QuizApp.model.Response;
import com.GitProject.QuizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String type,@RequestParam int numQ,@RequestParam String title){
        return quizService.createQuiz(type,numQ,title);
    }

    @GetMapping("getQuiz/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable String id){
        return quizService.getQuiz(id);

    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitResponse(@PathVariable String id,@RequestBody List<Response> response){
        return quizService.submitResponse(id,response);
    }
}
