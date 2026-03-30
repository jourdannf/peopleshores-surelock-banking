import { Component, EventEmitter, Input, Output } from '@angular/core';
import { NgIf, NgClass } from '@angular/common';

@Component({
  selector: 'app-popup',
  standalone: true,
  imports: [NgIf, NgClass],
  templateUrl: './popup.html',
  styleUrls: ['./popup.css']
})
export class PopupComponent {
  @Input() visible: boolean = false;
  @Input() title: string = '';
  @Input() message: string = '';
  @Input() type: 'confirm' | 'success' | 'error' | 'warning' = 'confirm';

  @Output() confirmed = new EventEmitter<void>();
  @Output() cancelled = new EventEmitter<void>();
  @Output() closed = new EventEmitter<void>();

  onConfirm() {
    this.confirmed.emit();
  }

  onCancel() {
    this.cancelled.emit();
  }

  onClose() {
    this.closed.emit();
  }

  get isConfirmType(): boolean {
    return this.type === 'confirm';
  }
}