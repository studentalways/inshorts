package com.example.inshorts.service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.Response;
import tools.jackson.databind.ObjectMapper;

@Service
public class LLMService {
	
	private final String API_KEY = System.getenv("OPENROUTER_KEY");
	
	private final String OPEN_AI_URL = "https:///openrouter.ai/api/v1/chat/completions";
	
	public String callLLM(String prompt) throws IOException{
		
		ObjectMapper mapper = new ObjectMapper();
		
		Map<String, Object> request = new HashMap<String, Object>();
		
		request.put("model", "gpt-4-turbo");
		List<Map<String, String>> messages = List.of(Map.of("role", "user", "content", prompt));
		
		request.put("messages", messages);
		request.put("max_tokens", 512);
		
		String body = mapper.writeValueAsString(request);
		
		OkHttpClient client = new OkHttpClient();
		
		
		
		MediaType JSON = MediaType.parse("application/json");
		
		RequestBody requestbody = RequestBody.create(body, JSON);
		
		Request req = new Request.Builder().url(OPEN_AI_URL)
				.addHeader("Authorization", "Bearer "+API_KEY)
			    .addHeader("Content-Type", "application/json")
				.post(requestbody).build();
		
		Response response = client.newCall(req).execute();
		
		return response.body().string();
	}
	
	public String extractIntent(String query) throws Exception{
		String prompt = """ 
				Classify the user query into one intent and entities.
				
				Posisble intents:
				1. category
				2. nearby
				3. source
				4. score
				
				Return JSON format:
				{
					"entities": [],
					"intent": "category | nearby | source | score"
				}
				
				Query %s
				""".formatted(query);
		
		return callLLM(prompt);
	}

}
