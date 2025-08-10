package com.stock.stockrecommendation.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import yahoofinance.Stock;
import yahoofinance.YahooFinance;

import java.io.IOException;

@Service
public class StockService {

    private final WebClient webClient;

    private RestTemplate restTemplate;
    private static final String API_KEY = "9bef33d836msh3be4298b7cc8dbdp1af5b6jsn868bc846d01b";
    private static final String HOST = "https://yahoo-finance-real-time1.p.rapidapi.com/stock/get-options?symbol=WOOF&lang=en-US&region=US";

    public StockService(WebClient.Builder webClient){
        this.webClient= webClient.baseUrl("https://query1.finance.yahoo.com").build();
    }

    public String getStockDetails(String symbol) throws IOException {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("x-rapidapi-key",API_KEY);
        httpHeaders.set("x-rapidapi-host","yahoo-finance-real-time1.p.rapidapi.com");

        return webClient
                .method(HttpMethod.GET)
                .uri(String.format(HOST, symbol))
                .headers(httpHeader -> httpHeader.addAll(httpHeaders))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
