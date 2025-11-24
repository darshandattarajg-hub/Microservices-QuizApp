package com.dg.Quizz.controller;


import com.dg.Quizz.model.Question;
import com.dg.Quizz.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {


    @Autowired
    private QuestionService questionService;

    @GetMapping("allQuestions")
   public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
   }

   @GetMapping("category/{cat}")
    public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable("cat") String category){
        return questionService.getQuestionsByCategory(category);
   }


   @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
   }

    @PutMapping("update")
    public ResponseEntity<String> updateQuestion(@RequestBody Question question){
        return questionService.updteQuestion(question);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable("id") String id){
        return questionService.deleteQuestion(id);
    }
}
