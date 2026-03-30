import { Component } from '@angular/core';
import { Header } from '../header/header';
import { Tab } from './components/tab/tab';

@Component({
  selector: 'create-transaction-page',
  imports: [Header, Tab],
  templateUrl: './create-transaction-page.html',
  styleUrl: './create-transaction-page.css',
})
export class CreateTransactionPage {}
