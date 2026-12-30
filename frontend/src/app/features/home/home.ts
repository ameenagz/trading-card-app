import { Component, inject } from "@angular/core";
import { Router, RouterLink } from "@angular/router";
import { FormsModule } from "@angular/forms";

import { TradingCard } from '../cards/models/trading-card.model';

@Component({
    selector: 'app-home',
    standalone: true,
    imports: [FormsModule, RouterLink],
    templateUrl: './home.html',
    styleUrl: './home.css'
})
export class Home{
    private router = inject(Router);
    searchQuery = '';

    categories: string[] = [
        'Pokemon',
        'Baseball',
        'Yu-Gi-Oh!',
        'Magic: The Gathering'
    ];

    featuredDeals: string[] = [
        'Featured Deal / Offer 1',
        'Featured Deal / Offer 2'
    ];

    cartItemCount = 0;
    hasPurchaseHistory = false;
    suggestedCards: TradingCard[] = [];
    
    searchCards(): void {
        const query = this.searchQuery.trim();
        
        if(!query){return;}
        
        this.router.navigate(['/search'],{
            queryParams: {
                query: query
            }
        });
    }

    searchByCategory(category: string): void {
        this.router.navigate(['/search'],{
            queryParams: {
                game: category
            }
        });
    }
}