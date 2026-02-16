import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CashbookOverview } from './cashbook-overview';

describe('CashbookOverview', () => {
  let component: CashbookOverview;
  let fixture: ComponentFixture<CashbookOverview>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CashbookOverview]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CashbookOverview);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
