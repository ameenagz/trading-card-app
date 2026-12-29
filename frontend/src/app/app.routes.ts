import { Routes } from '@angular/router';

export const routes: Routes = [
{
    path: 'cards/:id',
    loadComponent: () =>
        import('./features/cards/pages/card-details').then(m => m.CardDetails)
}
];
