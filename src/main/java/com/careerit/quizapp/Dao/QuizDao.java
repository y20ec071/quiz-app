package com.careerit.quizapp.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerit.quizapp.Model.Quiz;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
