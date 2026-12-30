import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { MarketplaceHeader } from './shared/components/marketplace-header/marketplace-header';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, MarketplaceHeader],
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('frontend');
}
