import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { TransactionsComponentPage } from './transactions-component-page/transactions-component-page';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, TransactionsComponentPage],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('webapp');
}
