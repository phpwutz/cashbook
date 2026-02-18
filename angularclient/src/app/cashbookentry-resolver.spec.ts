import { TestBed } from '@angular/core/testing';
import { ResolveFn } from '@angular/router';

import { cashbookentryResolver } from './cashbookentry-resolver';

describe('cashbookentryResolver', () => {
  const executeResolver: ResolveFn<boolean> = (...resolverParameters) => 
      TestBed.runInInjectionContext(() => cashbookentryResolver(...resolverParameters));

  beforeEach(() => {
    TestBed.configureTestingModule({});
  });

  it('should be created', () => {
    expect(executeResolver).toBeTruthy();
  });
});
