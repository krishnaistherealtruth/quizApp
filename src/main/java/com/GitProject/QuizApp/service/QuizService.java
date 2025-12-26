package com.GitProject.QuizApp.service;


import com.GitProject.QuizApp.model.QuestionWrapper;
import com.GitProject.QuizApp.model.Question;
import com.GitProject.QuizApp.model.Quiz;
import com.GitProject.QuizApp.model.Response;
import com.GitProject.QuizApp.repository.QuestionRepository;
import com.GitProject.QuizApp.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizRepository;

    @Autowired
    QuestionRepository questionRepository;


    public ResponseEntity<String> createQuiz(String type, int numQ, String title) {

        try{
            List<Question> questions=questionRepository.findRandomQuestionByType(numQ,type);

            System.out.println("Fetched questions count = " + questions.size());

            Quiz quiz=new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(questions);
            quizRepository.save(quiz);
            return new ResponseEntity<>("success", HttpStatus.OK);
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Failure", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(String id) {

        Optional<Quiz> quiz=quizRepository.findById(id);

        List<Question> questionFromDb=quiz.get().getQuestions();
        List<QuestionWrapper> questionToUser=new ArrayList<>();

        for(Question q:questionFromDb){
            QuestionWrapper qw=new QuestionWrapper(q.getIndexNo(),q.getOption1(),q.getOption2(),q.getOption3()
            ,q.getOption4(),q.getQuestion());
            questionToUser.add(qw);
        }

        return new ResponseEntity<>(questionToUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> submitResponse(String id, List<Response> response) {

        Quiz quiz=quizRepository.findById(id).get();
        int count=0;
        List<Question> questions=quiz.getQuestions();
        int i=0;
        for(Response r:response){
            if(r.getCorrect_answer().equals(questions.get(i).getCorrect_answer())){
                count++;
            }
            i++;
        }
        return new ResponseEntity<>(count,HttpStatus.OK);
    }
}
