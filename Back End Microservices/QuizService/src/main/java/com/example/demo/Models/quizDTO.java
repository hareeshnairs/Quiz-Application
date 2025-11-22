package com.example.demo.Models;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class quizDTO {

	private String category;
	private int numQ;
	private String title;
	
	public quizDTO() {
		// TODO Auto-generated constructor stub
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getNumQ() {
		return numQ;
	}

	public void setNumQ(int numQ) {
		this.numQ = numQ;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
}
