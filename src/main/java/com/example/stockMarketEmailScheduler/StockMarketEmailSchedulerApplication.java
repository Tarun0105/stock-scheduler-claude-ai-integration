package com.example.stockMarketEmailScheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class StockMarketEmailSchedulerApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockMarketEmailSchedulerApplication.class, args);
	}

}
