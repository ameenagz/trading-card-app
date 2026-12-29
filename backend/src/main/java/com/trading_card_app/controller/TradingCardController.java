package com.trading_card_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/cards")
public class TradingCardController {
    
    private final TradingCardService service;
    
    public TradingCardController(TradingCardService service){
        this.service = service;
    }
    
    @GetMapping("/search")
    public List<TradingCard> searchCards(@RequestParam String query){
        return service.searchCards(query);
    }

    @GetMapping("/category/{game}")
    public List<TradingCard> getCardsByGame(@PathVariable String game){
        return service.getCardsByGame(game);
    }

    @GetMapping("/{id}")
    public TradingCard getCardById(@PathVariable Long id){
        return service.getCardById(id);
    }

    @PostMapping
    public TradingCard createCard(@RequestBody TradingCard card){
        return service.createCard(card);
    }
}
