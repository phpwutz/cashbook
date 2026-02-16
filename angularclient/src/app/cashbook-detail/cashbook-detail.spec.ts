import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CashbookDetail } from './cashbook-detail';

describe('CashbookDetail', () => {
  let component: CashbookDetail;
  let fixture: ComponentFixture<CashbookDetail>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CashbookDetail]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CashbookDetail);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
