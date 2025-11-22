package com.example.demo.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class response {
	
	@Id
	private int id;
	private String response;

	public response() {
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	@Override
	public String toString() {
		return "response [id=" + id + ", response=" + response + "]";
	}

	public response(int id, String response) {
		super();
		this.id = id;
		this.response = response;
	}
	
	
}
