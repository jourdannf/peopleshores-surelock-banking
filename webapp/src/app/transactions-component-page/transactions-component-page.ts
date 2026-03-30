import { Component, Input, signal } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { TransactionRow } from '../transaction-row/transaction-row';
import { KeyValuePipe } from '@angular/common';

@Component({
  selector: 'transactions-component-page',
  imports: [TransactionRow, KeyValuePipe],
  templateUrl: './transactions-component-page.html',
  styleUrl: './transactions-component-page.css',
})
export class TransactionsComponentPage {
  accountTransactions = new Map();
  prevDate:any = null;

  constructor(private route:ActivatedRoute){

  }

  ngOnInit():void {
    const id = this.route.snapshot.paramMap.get('accountId');
    //grab the data using route param

    this.accountTransactions.set("Date", [{
      time: "Time", 
      type: "Withdraw",
      accountNum: "7864",
      amount: "1000"
      }, 
      {
        time: "Time",
        type: "Deposit",
        accountNum: "7843",
        amount: "50"
      }]);
  }
  
  accountName!:string;

  isTheNextDay(date:any) {
    if(date == this.prevDate) {
      console.log("Made it here");
      return false;
    }else {
      // this.prevDate = date;
      console.log(this.prevDate);
      return true;
    }
  }
}
