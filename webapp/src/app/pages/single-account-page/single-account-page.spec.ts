import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SingleAccountPage } from './single-account-page';

describe('SingleAccountPage', () => {
  let component: SingleAccountPage;
  let fixture: ComponentFixture<SingleAccountPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SingleAccountPage],
    }).compileComponents();

    fixture = TestBed.createComponent(SingleAccountPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
