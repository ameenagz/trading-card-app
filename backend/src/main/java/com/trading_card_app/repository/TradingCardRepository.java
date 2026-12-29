package com.trading_card_app.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.trading_card_app.model.TradingCard;

@Repository
public interface TradingCardRepository extends JpaRepository<TradingCard, Long>{

    List<TradingCard> findByNameContainingIgnoreCase(String name);
    
    List<TradingCard> findByGameIgnoreCase(String game);

    List<TradingCard> findByGameIgnoreCaseAndNameContainingIgnoreCase(String game, String name);
}
