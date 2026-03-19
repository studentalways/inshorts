package com.example.inshorts.config;

import java.util.concurrent.Executor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
public class Config {
	
	//This should be used for TrendingService to store trending news.
	@Bean
	public RedisTemplate<String, Object>redisTemplate(RedisConnectionFactory factory){
		RedisTemplate<String, Object> template = new RedisTemplate<>();
		
		template.setConnectionFactory(factory);
		
		return template;
	}
	
	@Bean(name = "dbExecutor")
    public Executor dbExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);      // minimum threads
        executor.setMaxPoolSize(3);      // maximum threads
        executor.setQueueCapacity(25);    // queue size
        executor.setThreadNamePrefix("DB-Executor-");
        executor.initialize();
        return executor;
    }

}
