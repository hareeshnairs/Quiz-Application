package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.Models.question;
import com.example.demo.Models.questionWrapper;
import com.example.demo.Models.response;
import com.example.demo.Repository.questionRepo;



@Service
public class questionService {
	
	@Autowired
	private questionRepo dao;

	public ResponseEntity<List<question>> getAllQuestions() {
		List<question> questions = dao.findAll();
		System.out.println(questions);
		try {
			return new ResponseEntity(dao.findAll(),HttpStatus.OK);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return  new ResponseEntity(new ArrayList<>(),HttpStatus.BAD_REQUEST);
		
	}

	public  List<question> getQuestionBycategory(String category) {
		return dao.findByCategory(category);
	}

	public question add(question quest) {
		return dao.save(quest);
		
	}

	public ResponseEntity<List<Integer>> generateQuizQuestions(String category, int numQ) {
		List<Integer> questions =dao.findRandomquestionsByCategory(category);

		questions=questions.stream().limit(numQ).toList();
		 
		return new ResponseEntity(questions,HttpStatus.CREATED);
	}

	public ResponseEntity<List<questionWrapper>> getquestions(List<Integer> questionIds) {
		List<questionWrapper> wrappers = new  ArrayList<>();
		
		List<question> questions = new ArrayList<>();
		
		for(Integer id : questionIds)
		{
			questions.add(dao.findById(id).get());
			
		}
		
		for(question question : questions )
		{
			questionWrapper wrapper = new questionWrapper();
			wrapper.setId(question.getId());
			wrapper.setQuestionTitle(question.getQuestionTitle());
			wrapper.setOption1(question.getOption1());
			wrapper.setOption2(question.getOption2());
			wrapper.setOption3(question.getOption3());
			wrapper.setOption4(question.getOption4());
			wrappers.add(wrapper); 
		}
		
		return new ResponseEntity<>(wrappers,HttpStatus.OK);
	}

	public ResponseEntity<Integer> getScore(List<response> responses) {
		

		
		int right=0;

		for(response response : responses)
		{
			question question = dao.findById(response.getId()).get();
			if(response.getResponse().equals(question.getRightAnswer()))
			{
				right=right+1;
			} 
		}
		
		
		return new ResponseEntity<>(right,HttpStatus.OK);
	}

	
	
}
