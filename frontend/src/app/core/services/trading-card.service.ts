import { HttpClient, HttpParams } from "@angular/common/http";
import { Injectable, inject } from "@angular/core";
import { TradingCard } from "../../features/cards/models/trading-card.model";
import { CardSearchResult } from "../../features/cards/models/card-search-result.model";

@Injectable({
    providedIn: 'root'
})
export class TradingCardService{
    
    private http = inject(HttpClient);
    private apiUrl = 'http://localhost:8080/api/cards';

    getAllCards(){return this.http.get<TradingCard[]>(this.apiUrl);}
    
    searchCards(query: string, selectedGame: string){
        let params = new HttpParams();
        if(query.trim()){
            params = params.set('query', query.trim());
        }
        if(selectedGame){
            params = params.set('game', selectedGame);
        }
        return this.http.get<CardSearchResult[]>(
            `${this.apiUrl}/search`,
            {params}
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