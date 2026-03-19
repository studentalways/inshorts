package com.example.inshorts.pojo;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class LlmResponseObj {
	
	private List<String> entities;
	private String intent;
	
	public LlmResponseObj() {
		intent = null;
		entities = new ArrayList<String>();
	}
	
	public LlmResponseObj(String intent, List<String> entities) {
		this.intent = intent;
		this.entities = entities;
	}
	
	public List<String> getEntities() {
		return entities;
	}
	public void setEntities(List<String> entities) {
		this.entities = entities;
	}
	public String getIntent() {
		return intent;
	}
	public void setIntent(String intent) {
		this.intent = intent;
	}
	
	

}
