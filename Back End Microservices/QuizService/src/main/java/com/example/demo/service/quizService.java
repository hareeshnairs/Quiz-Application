package com.example.demo.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Feign.quizFeignInterface;
import com.example.demo.Models.question;
import com.example.demo.Models.questionWrapper;
import com.example.demo.Models.quiz;
import com.example.demo.Models.response;
import com.example.demo.Repository.quizRepo;


@Service
public class quizService {


	
	@Autowired
	private quizRepo dao;
	@Autowired
    private quizFeignInterface inter;


	public ResponseEntity create(String category, int numQ, String title) {
 
		List<Integer> questions = 
				inter.generateQuizQuestion(category, numQ).getBody();
		quiz q = new quiz();
		q.setTitle(title);
		q.setQuestionsId(questions);
		dao.save(q);
		
		return new ResponseEntity("success",HttpStatus.CREATED);
	}

	public ResponseEntity<List<questionWrapper>> getQuizQuestion(int id) {
		
		quiz q = dao.findById(id).get();
		List<Integer> questionIds=q.getQuestionsId();
		
		ResponseEntity<List<questionWrapper>> questions=inter.getquestions(questionIds);
		
		return questions;
		
		
	}

	public ResponseEntity<Integer> calculateresult(int id, List<response> responses) {

		ResponseEntity<Integer> score=inter.getScore(responses);
		return score;
	}

	

}
