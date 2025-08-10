package com.stock.stockrecommendation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class StockRecommendationApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockRecommendationApplication.class, args);
	}

	@Bean
	public RestTemplate getRestTemplet(){
		return new RestTemplate();
	}
}
