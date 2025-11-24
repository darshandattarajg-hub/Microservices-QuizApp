package com.dg.Quizz.service;

import com.dg.Quizz.model.Question;
import com.dg.Quizz.model.QuestionWrapper;
import com.dg.Quizz.model.Quiz;
import com.dg.Quizz.model.ResponseObj;
import com.dg.Quizz.repo.QuestionDAO;
import com.dg.Quizz.repo.QuizDAO;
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
    private QuizDAO quizDAO;

    @Autowired
    private QuestionDAO questionDAO;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        List<Question> questions = questionDAO.findRandomQuestionsByCategory(category,numQ);
        quiz.setQuestions(questions);
        try{
            quizDAO.save(quiz);;
            return new ResponseEntity<>("Success" , HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Fail" , HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
        List<QuestionWrapper> questionsForUser = new ArrayList<>();
        try{
           Optional<Quiz> quiz = quizDAO.findById(id);
           List<Question> questinsFromDB = quiz.orElseThrow().getQuestions();
           for(Question q : questinsFromDB){
               questionsForUser.add(new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4()));
           }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResults(Integer id, List<ResponseObj> responseObj) {
        Integer rightAns = 0;
        try{
            Optional<Quiz> quiz = quizDAO.findById(id);
            List<Question> questinsFromDB = quiz.orElseThrow().getQuestions();
            for(ResponseObj obj : responseObj){
                for(Question q : questinsFromDB){
                    if(obj.getId() == q.getId()){
                        if(obj.getResponse().equals(q.getRightAnswer())){
                            rightAns++;
                        }
                        break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(rightAns, HttpStatus.OK);
    }
}
