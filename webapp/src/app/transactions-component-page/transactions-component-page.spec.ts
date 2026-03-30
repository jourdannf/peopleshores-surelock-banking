import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TransactionsComponentPage } from './transactions-component-page';

describe('TransactionsComponentPage', () => {
  let component: TransactionsComponentPage;
  let fixture: ComponentFixture<TransactionsComponentPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TransactionsComponentPage],
    }).compileComponents();

    fixture = TestBed.createComponent(TransactionsComponentPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
