import { HttpClient } from "@angular/common/http";
import { Injectable, inject } from "@angular/core";
import { TradingCard } from "../../features/cards/models/trading-card.model";

@Injectable({
    providedIn: 'root'
})
export class TradingCardService{
    
    private http = inject(HttpClient);
    private apiUrl = 'http://localhost:8080/api/cards';

    getAllCards(){return this.http.get<TradingCard[]>(this.apiUrl);}
    
    searchCards(query: string){
        return this.http.get<TradingCard[]>(
            `${this.apiUrl}/search`,
            {params: { query } }
        );
    }

    getCardsByCategory(game: string){
        return this.http.get<TradingCard[]>(
            `${this.apiUrl}/category/${encodeURIComponent(game)}`
        );
    }

    getCardById(id: number){
        return this.http.get<TradingCard>(
            `${this.apiUrl}/${id}`
        );
    }

}