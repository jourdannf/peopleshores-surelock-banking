import { Component, Input } from '@angular/core';
import { ControlValueAccessor, FormsModule, NG_VALUE_ACCESSOR, ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'input-field',
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './input-field.html',
  styleUrl: './input-field.css',
  providers: [{
    provide: NG_VALUE_ACCESSOR,
    multi: true,
    useExisting:InputField
  }]
})
export class InputField implements ControlValueAccessor {
  value:string|null = null;

  onChange = (value:string) => {};
  onTouched = () => {}
  disabled:boolean = false;

  
  @Input() placeholderText:string = "";

  @Input() label:string = "";

  @Input() type!:string;

  @Input() required!:boolean;

  @Input() fieldId!:string;

  @Input() formControlLabel!:string;

  updateValue(event:Event) {
    this.onChange((event.target as HTMLInputElement).value);
  }

  writeValue(value:string) {
    this.value = value;
  }

  registerOnChange(onChange: any): void {
    this.onChange = onChange;
  }

  registerOnTouched(onTouched: any): void {
    this.onTouched = onTouched;
  }

  setDisabledState(isDisabled: boolean): void {
    this.disabled = isDisabled;
  }

}
