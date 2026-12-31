import { CurrencyPipe } from "@angular/common";
import { Component, OnInit, computed, inject, signal } from "@angular/core";
import { ActivatedRoute, RouterLink } from "@angular/router";
import { TradingCardService } from "../../../core/services/trading-card.service";
import { CardSearchResult } from "../models/card-search-result.model";
import { takeUntilDestroyed } from "@angular/core/rxjs-interop";
import { catchError, finalize } from "rxjs";


@Component({
    selector: 'app-card-search',
    standalone: true,
    imports: [RouterLink, CurrencyPipe],
    templateUrl: './card-search.html',
    styleUrl: './card-search.css'
})
export class CardSearch implements OnInit{
    private cardService = inject(TradingCardService)
    private route = inject(ActivatedRoute);

    results = signal<CardSearchResult[]>([]);

    loading = signal(false);
    errorMessage = signal('');

    searchQuery = '';
    selectedGame = '';

    readonly pageSize = 20;
    currentPage = signal(1);

    totalPages = computed(() =>
        Math.ceil(this.results().length / this.pageSize));

    visibleResults = computed(() => {
        const startIndex = (this.currentPage() - 1) * this.pageSize;

        return this.results().slice(
            startIndex, startIndex + this.pageSize
        );
    });

    pageNumbers = computed(() => {
        const total = this.totalPages();
        const current = this.currentPage();

        if(total === 0){
            return [];
        }

        const start = Math.max(1, Math.min(current - 2, total - 4));

        const end = Math.min(total, start + 4);

        return Array.from(
            {length: end - start + 1},
        (_, index) => start + index);
    });

    ngOnInit(): void {
        this.route.queryParamMap
            .pipe(takeUntilDestroyed())
            .subscribe(params => {
                this.searchQuery = params.get('query') ?? '';
                this.selectedGame = params.get('game') ?? '';
                this.currentPage.set(1);
                this.loadCards();
            });
    }

    private loadCards(): void{
        this.loading.set(true);
        this.errorMessage.set('');

        this.cardService.searchCards(
            this.searchQuery, this.selectedGame
        ).pipe(
            catchError(() => {
                this.errorMessage.set('Unable to load cards. Please try again.');
                return [];
            }),
            finalize(() => {
                this.loading.set(false);
            })
        ).subscribe(results => {
            this.results.set(results);
        });
    }

    goToPage(page: number): void{
        if(page < 1 || page > this.totalPages()){return;}
        
        this.currentPage.set(page);

        window.scrollTo({
            top: 0,
            behavior: 'smooth'
        });
    }
}