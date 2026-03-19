package com.example.inshorts.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inshorts.model.Articles;
import com.example.inshorts.pojo.LlmResponseObj;
import com.example.inshorts.util.HaversineUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class NewsService {
	
	private static final Logger log = LoggerFactory.getLogger(NewsService.class);
	
	private final int LIMIT = 5;
	
	@Autowired
	private LLMService llmService;
	
	@Autowired
	private DbService dbService;
	
	public List<Articles> byCategory(String category){
		
		return dbService.fetchByCategory(category).stream().limit(LIMIT).toList();		
	}
	
	public List<Articles> byScore(double threshold){
		
		return dbService.fetchByScore(threshold).stream().limit(LIMIT).toList();
	}
	
	public List<Articles> bySource(String source){
		
		return dbService.fetchBySource(source).stream().limit(LIMIT).toList();
	}
	
	public List<Articles> search(String query){
		return dbService.fetchBySearch(query).stream().limit(LIMIT).toList();
	}
	
	public Articles byId(UUID id){
		return dbService.fetchById(id);
	}
	
	public List<Articles> processQuery(String query, double lat, double lon) throws Exception{
		String llmRespone = llmService.extractIntent(query);
		
		log.info(this.getClass().getName() + " processQuery "+ "llm response received.");
		
		LlmResponseObj response = parseIntent(llmRespone);
		
		log.info(this.getClass().getName() + " processQuery "+ " intent "+response.getIntent());
		log.info(this.getClass().getName() + " processQuery "+ " entities "+response.getEntities() );
		
		if(response.getIntent().equals("nearby")) {			
			return fetchNearBy(lat, lon);
		} else if(response.getIntent().equals("category")){
			
			List<List<Articles>> futures = response.getEntities().stream()
		            .map(dbService::fetchByCategory)
		            .collect(Collectors.toList());

		        return futures.stream()
		            .flatMap(List::stream)
		            .collect(Collectors.toList());
		} else if(response.getIntent().equals("source")){
			List<List<Articles>> futures = response.getEntities().stream()
		            .map(dbService::fetchBySource)
		            .collect(Collectors.toList());

		        return futures.stream()
		            .flatMap(List::stream)
		            .collect(Collectors.toList());
		}else {
			return search(query);
		}
	}
	
	public List<Articles> fetchNearBy(double lat, double lon){
		List<Articles> articles = dbService.fetchAll();
		
		return articles.stream().sorted(Comparator.comparingDouble(a->HaversineUtil.distance(lat, lon, a.getLatitude(), a.getLongitude()))).limit(LIMIT).toList();
	}
	
	private LlmResponseObj parseIntent(String llmResponce) {
		 ObjectMapper mapper = new ObjectMapper();
		 
		 JsonNode root;
		 JsonNode contentJson = null;
		 LlmResponseObj response = null;
		try {
			root = mapper.readTree(llmResponce);
			
			if(root.get("choices") == null) {
				throw new RuntimeException("Invalid LLM response: "+ llmResponce);
			}
			String content = root.path("choices").get(0)
                    .path("message")
                    .path("content")
                    .asText();
			String cleaned = content.replaceAll("```json", "")
                    .replaceAll("```", "")
                    .trim();

			log.info(this.getClass().getName() + " processQuery "+ " LLM Output" +cleaned);
			 
			 contentJson = mapper.readTree(cleaned); 
			 
			 JsonNode entitiesNode = contentJson.get("entities");
			 List<String> entities = new ArrayList<>();

			 for (JsonNode node : entitiesNode) {
			     entities.add(node.asText());
			 }			 
			 response = new LlmResponseObj(contentJson.get("intent").asText(), entities);
			 
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 return response;
		 
	}

}
