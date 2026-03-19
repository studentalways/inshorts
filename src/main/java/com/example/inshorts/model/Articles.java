package com.example.inshorts.model;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.JoinColumn;


/*
 * Entity "Article" is there in DB
 * 
 * */
@Entity
@Table(name = "articles")
public class Articles {
	
	@Id
	private UUID id;
	private String title;
	
	@Column(length=2000)
	private String description;
	
	private String url;

	@JsonProperty("publication_date")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private Date publicationDate;
	
	@ElementCollection
    @CollectionTable(
        name = "articles_category",
        joinColumns = @JoinColumn(name = "article_id")
    )
    @Column(name = "category")
	private List<String> category;
	
	@JsonProperty("relevance_score")
	private double relevanceScore;
	
	@JsonProperty("source_name")
	private String sourceName;
	
	private double latitude;
	
	private double longitude;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public Date getPublicationDate() {
		return publicationDate;
	}

	public void setPublicationDate(Date publicationDate) {
		this.publicationDate = publicationDate;
	}

	public List<String> getCategory() {
		return category;
	}

	public void setCategory(List<String> category) {
		this.category = category;
	}

	public double getRelevanceScore() {
		return relevanceScore;
	}

	public void setRelevanceScore(double relevanceScore) {
		this.relevanceScore = relevanceScore;
	}

	public String getSourceName() {
		return sourceName;
	}

	public void setSourceName(String sourceName) {
		this.sourceName = sourceName;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
}
