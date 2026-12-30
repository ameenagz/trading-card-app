import { Component, inject, signal } from "@angular/core";
import { FormsModule } from "@angular/forms";
import { Router, RouterLink } from "@angular/router";


@Component({
    selector: 'app-marketplace-header',
    standalone: true,
    imports: [FormsModule, RouterLink],
    templateUrl: './marketplace-header.html',
    styleUrl: './marketplace-header.css'
})
export class MarketplaceHeader{

    private router = inject(Router);

    searchQuery = '';

    menuOpen = signal(false);

    cartItemCount = 0;

    categories = [
        'Pokemon',
        'Baseball',
        'Yu-Gi-Oh!',
        'Magic: The Gathering'
    ];

    searchCards(): void{
        this.router.navigate(['/search'],{
            queryParams: {
                query: this.searchQuery.trim() || null
            }
        });
        this.menuOpen.set(false);
    }

    searchByCategory(category: string): void{
        this.router.navigate(['/search'],{
            queryParams: {
                game: category
            }
        });
        this.menuOpen.set(false);
    }

    toggleMenu(): void{
        this.menuOpen.update(open => !open);
    }
}