import { Component } from '@angular/core';
import { ButtonComponent } from '../../shared/components/button/button';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-single-account-page',
  standalone: true,
  imports: [CommonModule, ButtonComponent],
  templateUrl: './single-account-page.html',
  styleUrls: ['./single-account-page.css']
})
export class SingleAccountPageComponent {
  account = {
  name: 'Account Name',
  lastDigits: '7456',
  balance: 50000,
  accountNumber: '327487456',
  routingNumber: '1234'
};

  onCloseAccount() {
    console.log('Close account clicked');
  }

  onPay() {
    console.log('Pay clicked');
  }

  onTransfer() {
    console.log('Transfer clicked');
  }

  onDeposit() {
    console.log('Deposit clicked');
  }

  onWithdraw() {
    console.log('Withdraw clicked');
  }
}