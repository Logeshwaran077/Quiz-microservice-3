package com.microservicesquestion.quiz_service.Dao;


import com.microservicesquestion.quiz_service.Question.Quiz;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface QuizDao extends JpaRepository<Quiz, Integer> {
    @Query(value = "SELECT q.id FROM question q WHERE q.category = ?1 ORDER BY RAND() LIMIT ?2", nativeQuery = true)
    List<Integer> findRandomQuestionByCategory(@Param("categoryName") String category, @Param("numQuestions") int numQ);

}
