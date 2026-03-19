package com.example.inshorts.service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.inshorts.model.Articles;
import com.example.inshorts.repository.ArticlesRepository;

@Service
public class DbService {
	
	@Autowired
	private ArticlesRepository articleRepository;
	
	private final int LIMIT = 5;
	
	// Fetch all articles
    public List<Articles> fetchAll() {
        return articleRepository.findAll();
    }
    
    public Articles fetchById(UUID id) {
    	return articleRepository.findById(id).orElseThrow(()-> new RuntimeException(" Error Code 404: Article not found"));
    }

    // Fetch by category
    public List<Articles> fetchByCategory(String category) {
        return articleRepository.findByCategoryOrderByPublicationDateDesc(category).stream().limit(LIMIT).toList();
    }

    // Async version if you want to use thread pool
    @Async("dbExecutor")
    @Transactional(readOnly = true)
    public CompletableFuture<List<Articles>> fetchByCategoryAsync(String category) {
        return CompletableFuture.completedFuture(articleRepository.findByCategoryOrderByPublicationDateDesc(category).stream().limit(LIMIT).toList());
    }
    
    // Fetch by source
    public List<Articles> fetchBySource(String source) {
        return articleRepository.findBySourceNameOrderByPublicationDateDesc(source).stream().limit(LIMIT).toList();
    }

    // Async version if you want to use thread pool
    @Async("dbExecutor")
    @Transactional(readOnly = true)
    public CompletableFuture<List<Articles>> fetchBySourceAsync(String source) {
        return CompletableFuture.completedFuture(articleRepository.findBySourceNameOrderByPublicationDateDesc(source).stream().limit(LIMIT).toList());
    }
    
    // Fetch by score
    public List<Articles> fetchByScore(double threshold) {
        return articleRepository.findByRelevanceScoreGreaterThanOrderByRelevanceScoreDesc(threshold).stream().limit(LIMIT).toList();
    }
    
    // Async version if you want to use thread pool
    @Async("dbExecutor")
    @Transactional(readOnly = true)
    public CompletableFuture<List<Articles>> fetchByScoreAsync(double threshold) {
        return CompletableFuture.completedFuture(articleRepository.findByRelevanceScoreGreaterThanOrderByRelevanceScoreDesc(threshold).stream().limit(LIMIT).toList());
    }
    
    // Fetch by search query
    public List<Articles> fetchBySearch(String query) {
        return articleRepository.search(query).stream().limit(LIMIT).toList();
    }
}
