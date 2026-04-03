import { Routes } from '@angular/router';
import { LoginPageComponent } from './pages/login-page/login-page';
import { CreateTransactionPage } from './create-transaction-page/create-transaction-page';
import { AccountsPageComponent } from './pages/accounts-page/accounts-page';

export const routes: Routes = [{
    path: '',
    component: LoginPageComponent
}, 
{
    path: 'send-money',
    component: CreateTransactionPage
},
{
    path: 'my-accounts',
    component: AccountsPageComponent
}];
