	package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Models.question;
import com.example.demo.Models.questionWrapper;
import com.example.demo.Models.response;
import com.example.demo.service.questionService;



@RestController

@RequestMapping("/questions")
@CrossOrigin(origins = "http://localhost:4200")

public class QuestionController {
	
	@Autowired
	private questionService service;
	
	@GetMapping("/allQuestions")
	public ResponseEntity<List<question>> getAllQuestions()
	{
		return service.getAllQuestions();
	}
	
	@GetMapping("/category/{category}")
	public  List<question> getQuestionByCategory(@PathVariable String category)
	{
		 return service.getQuestionBycategory(category);
		 
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addQuestion(@RequestBody question quest)
	{
		
		
		try {
			return new ResponseEntity(service.add(quest),HttpStatus.CREATED);
		}
		catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>("failed", HttpStatus.BAD_REQUEST);
		}
		
	}
	
	@GetMapping("/generate")
	public ResponseEntity<List<Integer>> generateQuizQuestion(@RequestParam String  category, @RequestParam int numQ)
	{
		
		return service.generateQuizQuestions(category,numQ);
		
	}
	
	@PostMapping("/getquestions")
	public ResponseEntity<List<questionWrapper>> getquestions(@RequestBody List<Integer> questionIds)
	{
		return service.getquestions(questionIds);
	}
	
	@PostMapping("/score")
	
	public ResponseEntity<Integer> getScore(@RequestBody List<response> responses)
	{
		
		return service.getScore(responses);
		
	}
	
	

}
