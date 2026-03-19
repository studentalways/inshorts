package com.example.inshorts.service;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.example.inshorts.model.Articles;
import com.example.inshorts.repository.ArticlesRepository;

@Service
public class TrendingService {
	
	private static final String TRENDING_KEY = "trending:articles";
	
	@Autowired
	private RedisTemplate<String, Object> redisTemplate;
	
	@Autowired
	private ArticlesRepository articleRepo;
    
    
    //record viewing score of article
    public void recordView(UUID articleId) {
    	redisTemplate.opsForZSet().incrementScore(TRENDING_KEY, articleId, 1);
    }
    
    //fetch top N trending articles
    public List<Articles> getTrendingArticles(int limit){
    	Set<Object> articleIds = redisTemplate.opsForZSet().reverseRange(TRENDING_KEY, 0, limit -1);
    	
    	if(articleIds == null || articleIds.isEmpty()) {
    		return List.of();
    	}
    	
    	List<UUID> ids = articleIds.stream().map(Object::toString).map(UUID::fromString).collect(Collectors.toList());
    	
    	return articleRepo.findAllById(ids);
    }

}
