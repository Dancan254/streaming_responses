package com.javaguy.streaming_responses.repository;

import com.javaguy.streaming_responses.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> {
}
