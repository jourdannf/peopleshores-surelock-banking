import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ButtonComponent } from '../../shared/components/button/button';
import { AccountCardComponent } from '../../shared/components/account-card/account-card';
import { Header } from '../../header/header';
import { AccountsService } from './accounts-service';

@Component({

  selector: 'app-accounts-page',
  standalone: true,
  imports: [CommonModule, ButtonComponent, AccountCardComponent, Header],
  templateUrl: './accounts-page.html',
  styleUrls: ['./accounts-page.css']

})

export class AccountsPageComponent {

  constructor (private accountService:AccountsService) {

  }

  additionalAccount!:any;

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

  // ngOnInit() {
  //   this.additionalAccount = this.accountService.getSingleAccount(909009000).subscribe({
  //     next: (value:string) => {
  //       console.log("Sucessfully got:", value);
        

  //       this.accounts.push({
  //         name: this.additionalAccount.accountName,
  //         lastDigits: "9000",
  //         balance: this.additionalAccount.balance
  //       });
  //     }
  //   })
  // }

}
 
