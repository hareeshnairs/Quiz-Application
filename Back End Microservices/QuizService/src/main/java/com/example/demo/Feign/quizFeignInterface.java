package com.example.demo.Feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Models.questionWrapper;
import com.example.demo.Models.response;

@FeignClient("QUESTIONSERVICE")
public interface quizFeignInterface {
	
	@GetMapping("/questions/generate")
	public ResponseEntity<List<Integer>> generateQuizQuestion(@RequestParam String  category, @RequestParam int numQ);
	
	
	@PostMapping("/questions/getquestions")
	public ResponseEntity<List<questionWrapper>> getquestions(@RequestBody List<Integer> questionIds);
	
	
	@PostMapping("/questions/score")
	
	public ResponseEntity<Integer> getScore(@RequestBody List<response> responses);
	

}
