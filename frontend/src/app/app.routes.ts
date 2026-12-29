import { Routes } from '@angular/router';

export const routes: Routes = [
{
    path: '',
    loadComponent: () =>
        import('./features/home/home').then(m => m.home)
},
{
    path: 'search',
    loadComponent: () =>
        import('./features/cards/pages/card-search').then(m => m.CardSearch)
},
{
    path: 'cards/:id',
    loadComponent: () =>
        import('./features/cards/pages/card-details').then(m => m.CardDetails)
}
];
