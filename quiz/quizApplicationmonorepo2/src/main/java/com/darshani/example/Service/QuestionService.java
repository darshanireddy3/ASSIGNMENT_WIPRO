package com.darshani.example.Service;

import java.util.List;

import com.darshani.example.entities.Question;
import com.darshani.example.entities.Question.Category;

public interface QuestionService {
	Question createQuestion(Question question);
    Question getQuestionById(long id);
    List<Question> getAllQuestions();
    Question updateQuestion(long id, Question question);
    void deleteQuestion(long id);
}
