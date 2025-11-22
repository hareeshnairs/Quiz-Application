package com.example.demo.Models;

import java.util.List;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
@Entity
public class quiz {
	
	@Id
	@GenericGenerator(name="ref",strategy = "increment")
	@GeneratedValue(generator = "ref")
	private int id;
	private String title;
	
	@ElementCollection
	private List<Integer> questionsId;
	
	public quiz() {
		// TODO Auto-generated constructor stub
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public List<Integer> getQuestionsId() {
		return questionsId;
	}


	public void setQuestionsId(List<Integer> questionsId) {
		this.questionsId = questionsId;
	}


	@Override
	public String toString() {
		return "quiz [id=" + id + ", title=" + title + ", questionsId=" + questionsId + "]";
	}


	
	
	

}
