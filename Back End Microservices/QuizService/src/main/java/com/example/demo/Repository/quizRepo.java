package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Models.quiz;


@Repository
public interface quizRepo extends JpaRepository<quiz, Integer> {

}
