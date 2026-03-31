import { HttpClient } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";

interface TransactionParsed {
    time:string,
    type:string,
    accountNumber:string,
    amount:number
}

interface Transaction {
    date:Date,
    type:string,
    accountNumber:string,
    amount:number
}

@Injectable({providedIn: 'root'})
export class TransactionsPageService {
    private http = inject(HttpClient);

    parseTransactions(transactions:Transaction[]) {
        let transactionsMap = new Map<string, TransactionParsed[]|undefined>();
        
        for (let transaction of transactions) {
            let date:string = transaction.date.toDateString();
            
            if (transactionsMap.has(date)){
                let transactionsList = transactionsMap.get(date);

                transactionsList?.push({
                    time: transaction.date.toTimeString(),
                    type: transaction.type,
                    accountNumber: transaction.accountNumber,
                    amount: transaction.amount
                });

                transactionsMap.set(date, transactionsList);
            }else {
                transactionsMap.set(date, [{
                    time: transaction.date.toTimeString(),
                    type: transaction.type,
                    accountNumber: transaction.accountNumber,
                    amount: transaction.amount
                }]);
            }
        }

        return transactionsMap;
    }

    getTransactions(accountId:number) {
        //call account service to grab the accounts
        //once you have transactions from that account pass it into the parser
        //whatever you return from the parser should be returned to the component
    }
    
}