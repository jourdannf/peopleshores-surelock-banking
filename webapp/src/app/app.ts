
import { Component, signal } from '@angular/core';
import { SingleAccountPageComponent } from './pages/single-account-page/single-account-page';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [SingleAccountPageComponent],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
  protected readonly title = signal("Surelock");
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
}
