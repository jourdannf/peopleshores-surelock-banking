import { Component, signal } from '@angular/core';
import { LoginPageComponent } from './pages/login-page/login-page';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [LoginPageComponent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('webapp');
}
