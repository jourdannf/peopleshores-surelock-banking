import { Component, Input } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'input-field',
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './input-field.html',
  styleUrl: './input-field.css',
})
export class InputField {
  value = null;
  
  @Input() placeholderText:string = "";

  @Input() label:string = "";

  @Input() type!:string;

  @Input() required!:boolean;

  @Input() fieldId!:string;

  @Input() formControlLabel!:string;

}
