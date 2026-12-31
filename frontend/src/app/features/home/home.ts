import { Component, inject } from "@angular/core";
import { RouterLink } from "@angular/router";

import { TradingCard } from '../cards/models/trading-card.model';

@Component({
    selector: 'app-home',
    standalone: true,
    imports: [RouterLink],
    templateUrl: './home.html',
    styleUrl: './home.css'
})
export class Home{
    featuredDeals: string[] = [
        'Featured Deal / Offer 1',
        'Featured Deal / Offer 2'
    ];

    hasPurchaseHistory = false;
    suggestedCards: TradingCard[] = [];
}