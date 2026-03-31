import { Component, Input } from '@angular/core';

@Component({
  selector: 'dropdown',
  imports: [],
  templateUrl: './dropdown.html',
  styleUrl: './dropdown.css',
})
export class Dropdown {
  // label
  @Input() message!: string;

  // example
  accounts = ["account1", "account2", "account3"];
}
