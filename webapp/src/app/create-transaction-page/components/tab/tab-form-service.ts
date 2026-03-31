import { HttpClient } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";

interface Deposit {
    type:string,
    fromAccount:null,
    fromAccountSortCode:null,
    toAccount:number|null|undefined,
    toAccountSortCode:number|null,
    amount:number|null|undefined
}

@Injectable({providedIn: 'root'})
export class TabFormService {
    private http = inject(HttpClient);
    
    onSubmitDeposit(transaction:Deposit) {
        this.http.post("http://localhost:2020/transaction", {
            type: "DEPOSIT",
            fromAccount: null,
            fromAccountSortCode: null,
            toAccount: transaction.toAccount,
            toAccountSortCode: transaction.toAccountSortCode,
            amount: transaction.amount
        }).subscribe({
            next: (value) => {
                console.log("Sucessfully created:", value);
                return value;
            },
            error: (err) => {
                console.log("Error:", err);
                return null;
            }
        })
    }
}