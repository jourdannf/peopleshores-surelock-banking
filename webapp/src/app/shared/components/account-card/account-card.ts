import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output } from '@angular/core';

@Component({
  selector: 'app-account-card',
  imports: [CommonModule],
  templateUrl: './account-card.html',
  styleUrl: './account-card.css',
})
export class AccountCardComponent {
   
 @Input() name: string = '';
 @Input() lastDigits: string = '';
 @Input() balance: number = 0;
 
 @Output() viewTransactions = new EventEmitter<void>();
 onViewTransactions() {
   this.viewTransactions.emit();
 }

}
