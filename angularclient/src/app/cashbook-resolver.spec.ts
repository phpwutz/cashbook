import { TestBed } from '@angular/core/testing';
import { ResolveFn } from '@angular/router';

import { cashbookResolver } from './cashbook-resolver';

describe('cashbookResolver', () => {
  const executeResolver: ResolveFn<boolean> = (...resolverParameters) => 
      TestBed.runInInjectionContext(() => cashbookResolver(...resolverParameters));

  beforeEach(() => {
    TestBed.configureTestingModule({});
  });

  it('should be created', () => {
    expect(executeResolver).toBeTruthy();
  });
});
