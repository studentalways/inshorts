package com.example.inshorts.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.inshorts.model.Articles;
import com.example.inshorts.pojo.ArticleScore;
import com.example.inshorts.service.NewsService;
import com.example.inshorts.service.TrendingService;

@RestController
@RequestMapping("/api/v1/news")
public class NewsController {

	@Autowired
	private NewsService newsService;
	
	@Autowired
	private TrendingService trendingService;
	
	@GetMapping("/category")
	public List<Articles> category(@RequestParam String category){
		return newsService.byCategory(category);
	}
	
	@GetMapping("/score")
	public List<Articles> score(@RequestParam double threshold){
		return newsService.byScore(threshold);
	}
	
	@GetMapping("/search")
	public List<Articles> search(@RequestParam String query){
		return newsService.search(query);
	}
	
	@GetMapping("/query")
	public List<Articles> query(@RequestParam String query, @RequestParam double lat, @RequestParam double lon) throws Exception{
		return newsService.processQuery(query, lat, lon);
	}
	
	@GetMapping("/source")
	public List<Articles> source(@RequestParam String source) {
		return newsService.bySource(source);
	}
	
	@GetMapping("/nearby")
	public List<Articles> nearby(@RequestParam double lat, @RequestParam double lon) throws Exception{
		return newsService.fetchNearBy(lat, lon);
	}
	
	@GetMapping("/trending")
    public List<Articles> getTrending(@RequestParam double lat, @RequestParam double lon,
            @RequestParam(defaultValue = "10") int limit) {
        return trendingService.getTrendingArticles(limit);
    }

	@GetMapping("/article/{id}")
	public Articles getArticle(@PathVariable UUID id) {
		trendingService.recordView(id);
		
		return newsService.byId(id);
	}
}
