package com.example.inshorts.loader;

import java.io.File;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.example.inshorts.model.Articles;
import com.example.inshorts.repository.ArticlesRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


/*
 * DataLoader file loads news articles from news_data file in resource and saves to DB.
 * 
 * */

@Component
public class DataLoader implements CommandLineRunner{
	
	@Autowired
	ArticlesRepository repository;

	@Override
	public void run(String... args) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		
		InputStream inputstream = new ClassPathResource("news_data.json").getInputStream();
		
		List<Articles> articles = mapper.readValue(inputstream, new TypeReference<List<Articles>>() {});
		
		repository.saveAll(articles);
		
		System.out.println("Loaded articles: "+ articles.size());
		
	}

}
