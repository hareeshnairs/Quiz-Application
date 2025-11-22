package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Models.questionWrapper;
import com.example.demo.Models.quizDTO;
import com.example.demo.Models.response;
import com.example.demo.service.quizService;


@RestController
@RequestMapping("/quiz")
@CrossOrigin(origins = "http://localhost:4200")
public class QuizController {
	
	@Autowired
	private quizService service;
	
	@PostMapping("/create")
	public ResponseEntity createQuiz(@RequestBody quizDTO dto)
	{
		return service.create(dto.getCategory(),dto.getNumQ(),dto.getTitle());
		
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<List<questionWrapper>> getQuizQuestions(@PathVariable int id)
	{
		return service.getQuizQuestion(id);
		
	}
	
	@PostMapping("/submit/{id}")
	public ResponseEntity<Integer> submitQuiz(@PathVariable int id, @RequestBody List<response> responses)
	{
		
		
		return service.calculateresult(id,responses);
	}

}
   