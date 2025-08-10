package com.stock.stockrecommendation.controller;

import com.stock.stockrecommendation.service.StockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import yahoofinance.Stock;

import java.io.IOException;

@RestController("/")
public class StockController {

    private final StockService stockService;

    public StockController (StockService stockService){
        this.stockService=stockService;
    }

    @GetMapping("/stock/{symbol}")
    public ResponseEntity<String> getStock(@PathVariable String symbol) throws IOException {
        String stock = stockService.getStockDetails(symbol);
        return ResponseEntity.ok().body(stock);
    }

}
