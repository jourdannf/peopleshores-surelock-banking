import { CommonModule } from '@angular/common';
import { Component, Input, numberAttribute } from '@angular/core';

@Component({
  selector: 'transaction-row',
  imports: [CommonModule],
  templateUrl: './transaction-row.html',
  styleUrl: './transaction-row.css'
})
export class TransactionRow {
  @Input({required: true}) date!: string;
  @Input({required: true}) transactionType!: string;
  @Input({required: true}) accountNumber!: string;
  @Input({required: true}) amount!: string;

  @Input({required: true, transform: numberAttribute}) index!:number;

  isEven() {
    if (this.index % 2 == 0) {
      return true;
    }
    return false;
  }
  
}
