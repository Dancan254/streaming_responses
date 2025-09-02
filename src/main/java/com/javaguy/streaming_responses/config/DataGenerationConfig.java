package com.javaguy.streaming_responses.config;

import com.github.javafaker.Faker;
import com.javaguy.streaming_responses.entity.Stock;
import com.javaguy.streaming_responses.repository.StockRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Random;
import java.util.stream.IntStream;

@Component
@Order(1)
public class DataGenerationConfig implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataGenerationConfig.class);
    private final Faker faker = new Faker(Locale.of( "en-US" ));
    private final Random random = new Random();
    private final StockRepository stockRepository;
    // Predefined sectors and industries
    private final String[] sectors = {"Technology", "Healthcare", "Finance", "Energy", "Consumer Goods"};

    public DataGenerationConfig(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    //method to generate stock data
    public Stock generateAndSaveStock() {
        String name = faker.company().name();
        Stock stock =  Stock.builder()
                .name(name)
                .symbol(generateSymbolFromName(name))
                .value((500 * random.nextDouble()))
                .sector(randomSector())
                .industry(faker.company().industry())
                .build();
        return stockRepository.save(stock);
    }

    public void generateAndSaveSeveralStocks(int count) {
        IntStream.range(0, count)
                .forEach(i -> generateAndSaveStock());
    }

    @Override
    public void run(String... args) throws Exception {
        long start = System.currentTimeMillis();
        log.info("Starting data generation process...");
        generateAndSaveSeveralStocks(100000);
        long end = System.currentTimeMillis();
        long duration = end - start;
        log.info("Finished data generation process in {} ms...",  duration);
    }

    private static String generateSymbolFromName(String name) {
        return name.replaceAll("[^A-Za-z]", "")
                .toUpperCase()
                .substring(0, Math.min(4, name.length()));
    }
    // Pick a random sector
    private String randomSector() {
        return sectors[random.nextInt(sectors.length)];
    }

}
