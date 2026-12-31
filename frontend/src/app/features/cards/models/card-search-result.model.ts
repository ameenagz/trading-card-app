import { TradingCard } from "./trading-card.model";

export interface CardSearchResult extends TradingCard{
    listingId: number;
    sellerName: string;
    price: number;
    condition: string;
    status: 'IN_STOCK' | 'OUT_OF_STOCK';
}