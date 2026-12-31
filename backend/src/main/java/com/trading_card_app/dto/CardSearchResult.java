package com.trading_card_app.dto;

import java.math.BigDecimal;

public record CardSearchResult(
    Long id,
    Long listingId,
    String name,
    String game,
    String rarity,
    String cardNumber,
    String description,
    String sellername,
    String imageUrl,
    BigDecimal price,
    String condition,
    String status
) {}