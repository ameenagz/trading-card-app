package com.trading_card_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TradingCardRepository extends JpaRepository<TradingCard, Long>{

    List<TradingCard> findByNameContainingIgnoreCase(String name);
    
    List<TradingCard> findByGameIgnoreCase(String game);

    List<TradingCard> findByGameIgnoreCaseAndNameContainingIgnoreCase(String game, String name);
}
