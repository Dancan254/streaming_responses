package com.javaguy.streaming_responses.controller;

import com.javaguy.streaming_responses.entity.Stock;
import com.javaguy.streaming_responses.service.StreamingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class StreamingController {

    private final StreamingService streamingService;

    @GetMapping("/traditional")
    public ResponseEntity<List<Stock>> getAllStocks() {
        return new ResponseEntity<>(streamingService.getStocks(), HttpStatus.OK);
    }

    @GetMapping(value = "/flux", produces = "text/event-stream")
    public ResponseEntity<Flux<Stock>> getAllStocksFlux() {
        return new ResponseEntity<>(streamingService.getStocksFlux(), HttpStatus.OK);
    }
}
