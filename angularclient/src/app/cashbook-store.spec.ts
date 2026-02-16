import { TestBed } from '@angular/core/testing';

import { CashbookStore } from './cashbook-store';

describe('CashbookStore', () => {
  let service: CashbookStore;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CashbookStore);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
