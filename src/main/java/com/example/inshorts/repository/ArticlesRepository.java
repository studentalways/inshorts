package com.example.inshorts.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.inshorts.model.Articles;

@Repository
public interface ArticlesRepository extends JpaRepository<Articles, UUID>{
	
	List<Articles> findByCategoryOrderByPublicationDateDesc(String category);
	
	List<Articles> findBySourceNameOrderByPublicationDateDesc(String source);
	
	List<Articles> findByRelevanceScoreGreaterThanOrderByRelevanceScoreDesc(double score);
	
	@Query("""
			SELECT a FROM Articles a 
			WHERE lower(a.title) LIKE 
			lower(concat('%', :query, '%')) OR lower(a.description) LIKE lower(concat('%', :query, '%'))""")
	List<Articles> search(@Param("query") String query);

}
