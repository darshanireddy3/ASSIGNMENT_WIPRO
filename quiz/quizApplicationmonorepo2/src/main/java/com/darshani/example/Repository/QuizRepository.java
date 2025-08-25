package com.darshani.example.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.darshani.example.entities.Question;
import com.darshani.example.entities.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, Long> {


}
