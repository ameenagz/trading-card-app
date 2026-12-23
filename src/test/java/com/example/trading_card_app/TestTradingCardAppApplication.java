package com.example.trading_card_app;

import org.springframework.boot.SpringApplication;

public class TestTradingCardAppApplication {

	public static void main(String[] args) {
		SpringApplication.from(TradingCardAppApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
