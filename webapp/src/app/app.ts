
import { Component, signal } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import { Header } from './header/header';
import { CreateTransactionPage } from './create-transaction-page/create-transaction-page';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, CreateTransactionPage, RouterLink, Header],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
  protected readonly title = signal('SureLock');
}
