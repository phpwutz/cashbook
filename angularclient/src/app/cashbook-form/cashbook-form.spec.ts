import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CashbookForm } from './cashbook-form';

describe('CashbookForm', () => {
  let component: CashbookForm;
  let fixture: ComponentFixture<CashbookForm>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CashbookForm]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CashbookForm);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
