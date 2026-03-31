import { CommonModule } from '@angular/common';
import { Component, signal } from '@angular/core';
import { InputField } from '../../../input-field/input-field';
import { FormControl, FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { TabFormService } from './tab-form-service';
import { ButtonComponent } from '../../../shared/components/button/button';

@Component({
  selector: 'tab',
  imports: [CommonModule, InputField, FormsModule, ButtonComponent, ReactiveFormsModule],
  templateUrl: './tab.html',
  styleUrl: './tab.css',
})
export class Tab {
  constructor(private tabFormService:TabFormService) {}

  tabActive = signal([1,0,0]);

  switchActive(tabToSwitch:number) {
    let tabState:number[] = [];
    
    for (let i = 0; i < this.tabActive().length; i++) {
      if (i == tabToSwitch) {
        tabState[i] = 1;
      }else {
        tabState[i] = 0;
      }
    }


    this.tabActive.set(tabState);

  }

  isActive(tabIdx:number) {
    if (this.tabActive()[tabIdx] == 1) {
      return true;
    }

    return false;
  }

  onSubmitTransfer() {

  }

  depositForm = new FormGroup({
    toAccount: new FormControl(null),
    amount: new FormControl(null)
  });

  onSubmitDeposit() {
    let deposit = {

    }

    console.log(this.depositForm.value);

    // this.tabFormService.onSubmitDeposit();
  }

  onSubmitNewBank() {
    
  }
}
