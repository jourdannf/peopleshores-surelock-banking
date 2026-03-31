import { Component } from '@angular/core';
import { Header } from '../header/header';
import { Tab } from './components/tab/tab';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'create-transaction-page',
  imports: [Header, Tab, FormsModule],
  templateUrl: './create-transaction-page.html',
  styleUrl: './create-transaction-page.css',
})
export class CreateTransactionPage {}
