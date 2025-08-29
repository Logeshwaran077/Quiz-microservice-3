package com.microservicesquestion.quiz_service.QuestionService;


import com.microservicesquestion.quiz_service.Dao.QuizDao;
import com.microservicesquestion.quiz_service.Question.QuestionWrapper;
import com.microservicesquestion.quiz_service.Question.Quiz;
import com.microservicesquestion.quiz_service.Question.Response;
import com.microservicesquestion.quiz_service.feign.QuizInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    //    @Autowired
//    QuestionDao questionDao;
    @Autowired
    QuizDao quizDao;

    @Autowired
    QuizInterface quizInterface;
    public ResponseEntity<String> createQuiz(String categoryName, int numQuestions, String title) {

       List<Integer> questions = quizInterface.getQuestionsForQuiz(categoryName,numQuestions).getBody();
       Quiz quiz = new Quiz();
       quiz.setTitle(title);
       quiz.setQuestionIds(questions);
       quizDao.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
      Quiz quiz= quizDao.findById(id).get();
      List<Integer> questionIds = quiz.getQuestionIds();
      quizInterface.getQuestionsFromId(questionIds);
      ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsFromId(questionIds);
       return questions;
    }


    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {

    ResponseEntity<Integer> score = quizInterface.getScore(responses);
    return score;
    }
}
