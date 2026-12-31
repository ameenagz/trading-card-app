import { Routes } from '@angular/router';

export const routes: Routes = [
{
    path: '',
    loadComponent: () =>
        import('./features/home/home').then(m => m.Home)
},
{
    path: 'search',
    loadComponent: () =>
        import('./features/cards/pages/card-search').then(m => m.CardSearch)
},
/*{
    path: 'cards/:id',
    loadComponent: () =>
        import('./features/cards/pages/card-details').then(m => m.CardDetails)
},
{
    path: 'collection',
    loadComponent: () =>
        import('./features/collection/pages/my-collection').then(m => m.MyCollection)
},
{
    path: 'collectors/:id',
    loadComponent: () =>
        import('./features/collection/pages/collector-collection').then(m => m.CollectorCollection)
},*/
{
    path: '**',
    redirectTo: ''
}
];
