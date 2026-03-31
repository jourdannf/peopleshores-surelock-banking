import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ButtonComponent } from '../../shared/components/button/button';
import { AccountCardComponent } from '../../shared/components/account-card/account-card';

@Component({

  selector: 'app-accounts-page',
  standalone: true,
  imports: [CommonModule, ButtonComponent, AccountCardComponent],
  templateUrl: './accounts-page.html',
  styleUrls: ['./accounts-page.css']

})

export class AccountsPageComponent {
  accounts = [
    { name: 'Account Name', lastDigits: '7356', balance: 10000 },
    { name: 'Account Name', lastDigits: '7356', balance: 10000 },
    { name: 'Account Name', lastDigits: '7356', balance: 10000 },
    { name: 'Account Name', lastDigits: '7356', balance: 10000 },
    { name: 'Account Name', lastDigits: '7356', balance: 10000 },
    { name: 'Account Name', lastDigits: '7356', balance: 10000 }

  ];

  openAccount() {
    console.log('Open account clicked');
  }
  logout() {
    console.log('Logout clicked');
  }
  goToDashboard() {
    console.log('Dashboard clicked');
  }
  goToAccounts() {
    console.log('My Accounts clicked');
  }
  goToSendMoney() {
    console.log('Send Money clicked');
  }
  viewTransactions(account: { name: string; lastDigits: string; balance: number }) {
    console.log('View transactions for', account);
  }

  viewAllAccounts() {
  console.log('View all accounts clicked');
}

}
 
