package com.dg.Quizz.service;


import com.dg.Quizz.model.Question;
import com.dg.Quizz.repo.QuestionDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionDAO questionDAO;

    public ResponseEntity<List<Question>> getAllQuestions(){
       try{
           return new ResponseEntity<>(questionDAO.findAll(), HttpStatus.OK);
       } catch (Exception e) {
           e.printStackTrace();
       }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try{
            return new ResponseEntity<>(questionDAO.findAllByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
       ;

        try{
            questionDAO.save(question);
            return new ResponseEntity<>("success" , HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Fail" , HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> updteQuestion(Question question) {
        try{
            questionDAO.save(question);
            return new ResponseEntity<>("success" , HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Fail" , HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> deleteQuestion(String id) {
        try{
            questionDAO.deleteById(Integer.valueOf(id));
            return new ResponseEntity<>("Deleted" , HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Delete Failed" , HttpStatus.BAD_REQUEST);
    }
}
