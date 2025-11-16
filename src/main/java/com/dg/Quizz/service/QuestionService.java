package com.dg.Quizz.service;


import com.dg.Quizz.model.Question;
import com.dg.Quizz.repo.QuestionDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionDAO questionDAO;

    public List<Question> getAllQuestions(){
        List<Question> list =questionDAO.findAll();
        System.out.println(list);
        return list;
    }
}
