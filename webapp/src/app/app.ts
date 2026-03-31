import { Component, signal } from '@angular/core';
import { SingleAccountPageComponent } from './pages/single-account-page/single-account-page';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [SingleAccountPageComponent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('webapp');
}
