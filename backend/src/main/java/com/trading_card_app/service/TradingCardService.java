package com.trading_card_app.service;

import org.springframework.stereotype.Service;

@Service
public class TradingCardService {
    
    private final TradingCardRepository repository;

    public TradingCardService(TradingCardRepository repository){
        this.repository = repository;
    }

    public List<TradingCard> searchCards(){
        if(query == null || query.isBlank()){
            return repository.findAll();
        }
        return repository.findByNameContainingIgnoreCase(query.trim());
    }

    public List<TradingCard> getCardsByGame(String game){
        return repository.findByGameIgnoreCase(game);
    }

    public TradingCard getCardById(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Card not found"));
    }

    public TradingCard createCard(TradingCard card){
        return repository.save(card);
    }
}
