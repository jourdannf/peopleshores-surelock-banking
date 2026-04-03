import { HttpClient } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";

interface AccountRequestBody{
    accountNumber:number
}

interface Account {
  sortCode:number,
  accountName:string,
  openingBalance:number,
  customerId:string,
  accountNumber:number,
  transactions:any[]
}

@Injectable({providedIn: 'root'})
export class AccountsService {
    private http = inject(HttpClient);

    getSingleAccount(accountNumber:number) {
        return this.http.get("http://localhost:2020/account/" + accountNumber);
    }

}