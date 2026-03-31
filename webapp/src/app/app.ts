
import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Header } from './header/header';
import { CreateTransactionPage } from './create-transaction-page/create-transaction-page';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, CreateTransactionPage],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
<<<<<<< HEAD
  protected readonly title = signal('SureLock');
=======
  showPopup = false;
  popupTitle = '';
  popupMessage = '';
  popupType: 'confirm' | 'success' | 'error' | 'warning' = 'confirm';

  openConfirmPopup() {
    this.popupTitle = 'Confirm Transaction';
    this.popupMessage = 'Are you sure you want to continue?';
    this.popupType = 'confirm';
    this.showPopup = true;
  }

   openSuccessPopup() {
    this.popupTitle = 'Success';
    this.popupMessage = 'Transfer completed successfully!';
    this.popupType = 'success';
    this.showPopup = true;
  }

  handleBackToAccount() {
    this.showPopup = false;
  }

  handleConfirmed() {
    this.showPopup = false;
    alert('Confirmed');
  }

  handleCancelled() {
    this.showPopup = false;
  }

  handleClosed() {
    this.showPopup = false;
  }
>>>>>>> main
}
