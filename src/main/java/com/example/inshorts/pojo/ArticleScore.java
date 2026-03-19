package com.example.inshorts.pojo;

import com.example.inshorts.model.Articles;

public class ArticleScore {
    private Articles article;
    private double score;

    public ArticleScore(Articles article, double score) {
        this.article = article;
        this.score = score;
    }

	public Articles getArticle() {
		return article;
	}

	public double getScore() {
		return score;
	}
    
    
    
}
