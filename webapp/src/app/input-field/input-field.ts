import { Component, Input } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'input-field',
  imports: [FormsModule],
  templateUrl: './input-field.html',
  styleUrl: './input-field.css',
})
export class InputField {
  @Input() placeholderText:String = "";

  @Input() label:String = "";

  @Input() value:String = "";
}
