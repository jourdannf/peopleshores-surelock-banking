import { Component, signal } from '@angular/core';
import { Dropdown } from './dropdown/dropdown';

@Component({
  selector: 'app-root',
  imports: [Dropdown],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('SureLock');
}
