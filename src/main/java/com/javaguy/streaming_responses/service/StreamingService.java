package com.javaguy.streaming_responses.service;

import com.javaguy.streaming_responses.entity.Stock;
import com.javaguy.streaming_responses.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
@Slf4j
public class StreamingService {

    private final StockRepository stockRepository;

    //traditional way of retrieving data
    public List<Stock> getStocks() {
        log.info("Getting stocks, traditional way");
        long start = System.currentTimeMillis();
        List<Stock> stocks = stockRepository.findAll();
        long end = System.currentTimeMillis();
        long duration = end - start;
        log.info("{} Stocks found in database in {} ms", stocks.size(), duration);
        return stocks;
    }

    //now let us use streams and see the difference
    public Flux<Stock> getStocksFlux() {
        log.info("Getting stocks, using flux");
        long start = System.currentTimeMillis();
        Flux<Stock> stockFlux = Flux.fromIterable(stockRepository.findAll());
        long end = System.currentTimeMillis();
        long duration = end - start;
        log.info("Found stocks in {} ms", duration);
        return stockFlux;
    }
}
